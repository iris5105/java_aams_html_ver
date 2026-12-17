/**
 * ============================================================================
 * Dynamic DropDownDataWindow (DDDW) Controller - f_dddwctl.js
 * PowerBuilder DDDW Dynamic Control & Data Retrieval Utility
 * ============================================================================
 */

(function (global) {
    'use strict';

    /**
     * Cache storage for DDDW options to avoid redundant network calls.
     */
    const dddwCache = new Map();

    /**
     * PowerBuilder f_dddwctl Core Helper
     * Dynamically retrieves DropDownDataWindow code/name options via REST API (/api/common/dddw)
     * or generates static options directly from add_data for 'dual' table (matching PowerBuilder f_dddwctl).
     *
     * Automatically transforms target HTML <select> elements into 2-column custom dropdowns
     * (.dddw-select-custom, .dddw-select-btn, .dddw-select-popup) when a target select element or selector is provided.
     *
     * PowerBuilder Source Signature:
     *   f_dddwctl (THIS, dddw_id, corp_gr, add_data, iseq, swhere)
     * Web Call Signatures:
     *   // 1. One-stop UI binding & data retrieval (파워빌더 1:1 드롭다운 컨트롤 변환):
     *   f_dddwctl (targetSelectEl, dddwId, corpGr, addData, seq, addWhere, config)
     *   f_dddwctl ('#filterDddw', 'dddw', corpGr, '', 1, "szx1pt.obj_id='W_...'")
     *
     *   // 2. Data-only Array retrieval (하위 호환성 100% 유지):
     *   f_dddwctl ('dddw | dual', gaa.corp_gr, "1,고객명순,,2,결산일순,", 1, "")
     *   f_dddwctl (dddwId, corpGr, addData, seq, addWhere)
     *   f_dddwctl (dddwId, seq, corpGr, addWhere, addOrderBy)
     *
     * @param {HTMLElement|string|Object} arg1 DropDownDataWindow ID or target <select> Element / selector
     * @param {string|number|Object} [param2] dddwId (if arg1 is target) or corp_gr or seq or config
     * @param {string} [param3] add_data or corp_gr
     * @param {number|string} [param4] seq or addWhere
     * @param {string} [param5] addWhere or addOrderBy
     * @param {string} [param6] addWhere (when shifted)
     * @param {Object} [param7] config (when shifted)
     * @returns {Promise<Array<{code: string, name: string}>>}
     */
    function f_dddwctl(arg1, param2, param3, param4, param5, param6, param7) {
        let targetSelect = null;
        let config = null;

        // 0. 타겟 select 엘리먼트 자동 감지
        const isElement = arg1 && (arg1.nodeType === 1 || (typeof HTMLElement !== 'undefined' && arg1 instanceof HTMLElement));
        const isSelectSelector = typeof arg1 === 'string' && (arg1.startsWith('#') || arg1.startsWith('.')) && typeof document !== 'undefined';
        const isSelectId = typeof arg1 === 'string' && typeof document !== 'undefined' && document.getElementById(arg1) && document.getElementById(arg1).tagName === 'SELECT';

        if (isElement) {
            targetSelect = arg1;
        } else if (isSelectSelector) {
            const el = document.querySelector(arg1);
            if (el && el.tagName === 'SELECT') {
                targetSelect = el;
            }
        } else if (isSelectId) {
            if (typeof param2 === 'string' || (param2 && typeof param2 === 'object')) {
                targetSelect = document.getElementById(arg1);
            }
        }

        let actualDddwId = "";
        let actualCorpGr = "";
        let add_data = "";
        let targetSeq = 1;
        let actualWhere = "";
        let actualOrderBy = "";

        // 1. 파라미터 매핑 및 쉬프트
        if (targetSelect) {
            // f_dddwctl(targetSelect, dddwId, corpGr, addData, seq, addWhere, config)
            if (param2 && typeof param2 === 'object' && !Array.isArray(param2)) {
                config = Object.assign({}, param2);
                actualDddwId = (config.dddwId || config.id || "").toString().trim();
                actualCorpGr = config.corpGr || "";
                add_data = config.addData || "";
                targetSeq = config.seq || 1;
                actualWhere = config.addWhere || "";
                actualOrderBy = config.addOrderBy || "";
            } else {
                actualDddwId = (param2 || "").toString().trim();
                actualCorpGr = (typeof param3 === 'string' && !param3.includes(',')) ? param3 : (param3 || "");
                add_data = param4 || "";
                targetSeq = (param5 != null && !isNaN(Number(param5))) ? parseInt(param5, 10) : 1;
                actualWhere = param6 || "";
                config = (param7 && typeof param7 === 'object') ? param7 : {};
            }
        } else {
            // 기존 데이터 전용 시그니처
            actualDddwId = (arg1 || "").toString().trim();

            // config 객체가 파라미터 중 전달되었는지 확인 ({ target: selectEl, ... })
            const allArgs = [param7, param6, param5, param4, param3, param2];
            const foundConfig = allArgs.find(a => a && typeof a === 'object' && !Array.isArray(a));
            if (foundConfig && (foundConfig.target || foundConfig.select || foundConfig.selectId)) {
                config = foundConfig;
                const cand = config.target || config.select || config.selectId;
                if (cand && (cand.nodeType === 1 || (typeof HTMLElement !== 'undefined' && cand instanceof HTMLElement))) {
                    targetSelect = cand;
                } else if (typeof cand === 'string' && typeof document !== 'undefined') {
                    targetSelect = document.querySelector(cand) || document.getElementById(cand);
                }
            }

            // 시그니처 1: f_dddwctl(dddwId, seq, corpGr, addWhere, addOrderBy)
            if (typeof param2 === 'number' || (typeof param2 === 'string' && /^\d{1,2}$/.test(param2.trim()) && (param4 == null || isNaN(Number(param4))))) {
                targetSeq = parseInt(param2, 10);
                actualCorpGr = (param3 && !param3.includes(',')) ? param3 : "";
                actualWhere = param4 || "";
                actualOrderBy = param5 || "";
            } 
            // 시그니처 2 (PB 1:1 매핑): f_dddwctl(dddwId, corpGr, add_data, seq, addWhere)
            // e.g. f_dddwctl ('dddw | dual', gaa.corp_gr, "1,고객명순,,2,결산일순,", 1, "")
            else {
                actualCorpGr = param2 || "";
                add_data = param3 || "";
                targetSeq = (param4 != null && !isNaN(Number(param4))) ? parseInt(param4, 10) : 1;

                // PowerBuilder f_dddwctl always appends the caller's sWhere,
                // regardless of the user's administrator authority.
                // Keep the condition intact so screen-specific DDDW filtering
                // (for example, the selected corp_gr in W_SZX0SE) is preserved.
                if (param5) actualWhere = param5;
            }
        }

        // 2. dddw_ID에서 ls_dddw_id 분리 (' | ' 기준)
        let ls_dddw_id = actualDddwId;
        if (actualDddwId.indexOf(' | ') > -1) {
            ls_dddw_id = actualDddwId.split(' | ')[1].trim();
        } else if (actualDddwId.includes('|')) {
            ls_dddw_id = actualDddwId.split('|').pop().trim();
        } else if (/^(fr_|to_|xx_)/i.test(actualDddwId)) {
            ls_dddw_id = actualDddwId.substring(3);
        }
        if (!ls_dddw_id) ls_dddw_id = 'dddw';

        if (targetSeq == null || isNaN(targetSeq)) {
            targetSeq = 1;
        }

        // 3. 파워빌더 소스: IF NOT F_NULL (add_data) THEN ... STEP 3 데이터 행 생성
        let addDataItems = [];
        if (add_data && typeof add_data === 'string' && add_data.includes(',')) {
            let la_data = add_data.split(',').map(s => s.trim());
            for (let ll = 0; ll < la_data.length; ll += 3) {
                let code = la_data[ll];
                let name = la_data[ll + 1];
                let attr = la_data[ll + 2];
                if (code !== undefined && name !== undefined && (code !== "" || name !== "")) {
                    let rowItem = {
                        code: code,
                        name: name || code,
                        attr: attr || "",
                        isDefault: (attr && attr.toLowerCase() === 'default'),
                        SEBU_CD: code,
                        SEBU_CD_NM: name || code,
                        cd: code,
                        dscr: name || code
                    };
                    if (name === '전체') {
                        addDataItems.unshift(rowItem);
                    } else {
                        addDataItems.push(rowItem);
                    }
                }
            }
        }

        // 4. 결과 리스트에 타겟 드롭다운 UI 자동 생성 헬퍼
        function finalizeResult(list) {
            if (targetSelect && typeof createSelectComponent === 'function') {
                const componentConfig = Object.assign({
                    codeTitle: (config && (config.codeTitle || config.codeHeader)) || "코드",
                    nameTitle: (config && (config.nameTitle || config.nameHeader)) || "명칭",
                    defaultVal: (config && config.defaultVal != null) ? config.defaultVal : targetSelect.value,
                    onSelect: (config && config.onSelect) || null
                }, config);
                const wrapper = createSelectComponent(targetSelect, list, componentConfig);
                list.target = targetSelect;
                list.wrapper = wrapper;
                list.selectValue = targetSelect.value;
            }
            return list;
        }

        // 5. 파워빌더 소스: IF ls_dddw_id<>'dual' THEN ... (dual인 경우 DB WDDDWCTL 조회 없이 add_data만 반환)
        if (ls_dddw_id.toLowerCase() === 'dual') {
            if (addDataItems.length > 0) {
                let def = addDataItems.find(it => it.isDefault) || addDataItems[0];
                addDataItems.defaultVal = def ? def.code : "";
            }
            return Promise.resolve(finalizeResult(addDataItems));
        }

        // 6. ls_dddw_id <> 'dual' 인 경우 DB WDDDWCTL 조회
        let url = `/api/common/dddw?dddwId=${encodeURIComponent(ls_dddw_id || 'corp_gr')}&seq=${encodeURIComponent(targetSeq)}`;
        if (actualCorpGr) url += `&corpGr=${encodeURIComponent(actualCorpGr)}`;
        if (actualWhere) url += `&addWhere=${encodeURIComponent(actualWhere)}`;
        if (actualOrderBy) url += `&addOrderBy=${encodeURIComponent(actualOrderBy)}`;

        const fetchPromise = (typeof global.safeFetchJson === 'function')
            ? global.safeFetchJson(url)
            : fetch(url).then(res => res.ok ? res.json() : []);

        return fetchPromise
            .then(list => {
                const rawList = Array.isArray(list) ? list : [];
                const normalizedList = rawList.map(item => {
                    const c = (item.code != null ? item.code : (item.SEBU_CD != null ? item.SEBU_CD : (item.cd != null ? item.cd : ''))).toString().trim();
                    const n = (item.name != null ? item.name : (item.SEBU_CD_NM != null ? item.SEBU_CD_NM : (item.dscr != null ? item.dscr : c))).toString().trim();
                    return {
                        code: c,
                        name: n,
                        SEBU_CD: c,
                        SEBU_CD_NM: n,
                        cd: c,
                        dscr: n
                    };
                });

                normalizedList.sort((a, b) => {
                    const codeA = (a.code || '').toString().trim();
                    const codeB = (b.code || '').toString().trim();
                    return codeA.localeCompare(codeB, undefined, { numeric: true, sensitivity: 'base' });
                });

                if (addDataItems.length > 0) {
                    for (let i = addDataItems.length - 1; i >= 0; i--) {
                        normalizedList.unshift(addDataItems[i]);
                    }
                }
                return finalizeResult(normalizedList);
            })
            .catch(err => {
                console.warn(`[f_dddwctl] Error loading DDDW (${ls_dddw_id}):`, err);
                const fallback = addDataItems.length > 0 ? addDataItems : [];
                return finalizeResult(fallback);
            });
    }

    /**
     * Retrieve multiple DDDW datasets simultaneously using Promise.all
     *
     * Example:
     *   f_dddwctl.retrieveMultiple({
     *       series_g1: ['series_g1', 1, "corp_gr='2200'"],
     *       bm_gr: ['bm_gr', 1],
     *       gugan: ['gugan', 1],
     *       ga: ['ga', 1]
     *   }).then(results => {
     *       console.log(results.series_g1, results.bm_gr);
     *   });
     *
     * @param {Object.<string, Array>} requestsMap Map of keys to f_dddwctl arguments
     * @returns {Promise<Object.<string, Array<{code: string, name: string}>>>}
     */
    f_dddwctl.retrieveMultiple = function (requestsMap) {
        const keys = Object.keys(requestsMap);
        const promises = keys.map(key => {
            const args = Array.isArray(requestsMap[key]) ? requestsMap[key] : [requestsMap[key]];
            return f_dddwctl(...args);
        });

        return Promise.all(promises).then(results => {
            const resultMap = {};
            keys.forEach((key, idx) => {
                resultMap[key] = results[idx] || [];
            });
            return resultMap;
        });
    };

    /**
     * Explicit one-stop DropDownDataWindow UI Binder
     *
     * @param {HTMLElement|string} targetSelect DOM Element or Selector for <select>
     * @param {string} dddwId DDDW Identifier
     * @param {string} [corpGr=""] Company Group code
     * @param {string} [addData=""] Static add_data CSV string
     * @param {number|string} [seq=1] Sequence number
     * @param {string} [addWhere=""] Dynamic WHERE clause
     * @param {Object} [config={}] Custom configuration (codeTitle, nameTitle, defaultVal, onSelect)
     * @returns {Promise<Array<{code: string, name: string}>>}
     */
    f_dddwctl.bind = function (targetSelect, dddwId, corpGr, addData, seq, addWhere, config) {
        return f_dddwctl(targetSelect, dddwId, corpGr, addData, seq, addWhere, config);
    };

    /**
     * Dynamic DDDW Dropdown Options Loader Helper
     * Loads DDDW data from server and automatically transforms target <select> into a 2-column dropdown.
     *
     * @param {string|HTMLElement} selectId DOM Element ID or Element for the <select> element
     * @param {string} dddwId DDDW Identifier
     * @param {number|string} [seq=1] Sequence number
     * @param {string} [addWhere=""] Dynamic WHERE clause
     * @param {string} [addOrderBy=""] Dynamic ORDER BY clause
     * @param {string} [defaultVal=""] Default selected code value
     * @param {Object} [config={}] Extra config
     */
    f_dddwctl.loadOptions = function (selectId, dddwId, seq, addWhere, addOrderBy, defaultVal, config) {
        const selectEl = (typeof selectId === 'string')
            ? (document.getElementById(selectId) || (typeof document !== 'undefined' ? document.querySelector(selectId) : null))
            : selectId;
        if (!selectEl) return Promise.resolve([]);

        let actualDefault = defaultVal;
        let actualWhere = addWhere || "";
        let actualSeq = seq;
        if (typeof seq !== 'number' && !(typeof seq === 'string' && /^\d+$/.test(seq))) {
            actualDefault = addOrderBy;
            actualWhere = seq || "";
            actualSeq = 1;
        }

        const compConfig = Object.assign({
            defaultVal: actualDefault,
            codeTitle: (config && config.codeTitle) || "코드",
            nameTitle: (config && config.nameTitle) || "명칭"
        }, config);

        return f_dddwctl(selectEl, dddwId, '', '', actualSeq, actualWhere, compConfig);
    };

    /**
     * Helper to look up DDDW Label/Name by Code value (useful for Tabulator formatters)
     * Maps SEBU_CD (code) -> SEBU_CD_NM (name)
     *
     * Overload Signatures:
     *   f_dddwctl.getLabel(optionsMap, columnKey, codeVal)
     *   f_dddwctl.getLabel(dddwList, codeVal)
     *
     * @param {Object|Array} mapOrList DDDW options map or option list
     * @param {string|number} keyOrCode Column key if 3 args, or codeVal if 2 args
     * @param {string|number} [codeVal] Code value (SEBU_CD) to look up if 3 args
     * @returns {string} Matching name label (SEBU_CD_NM) or original codeVal if not found
     */
    f_dddwctl.getLabel = function (mapOrList, keyOrCode, codeVal) {
        let dddwList;
        let targetCode;

        if (arguments.length >= 3 || (typeof mapOrList === 'object' && !Array.isArray(mapOrList) && mapOrList !== null)) {
            // Overload 1: (optionsMap, columnKey, codeVal)
            dddwList = mapOrList ? mapOrList[keyOrCode] : null;
            targetCode = codeVal;
        } else {
            // Overload 2: (dddwList, codeVal)
            dddwList = mapOrList;
            targetCode = keyOrCode;
        }

        if (targetCode == null || targetCode === '') return '';
        if (!Array.isArray(dddwList)) return String(targetCode);

        const strCode = String(targetCode).trim();
        const found = dddwList.find(item => {
            if (!item) return false;
            const itemCodeRaw = item.code != null ? item.code : (item.SEBU_CD != null ? item.SEBU_CD : item.cd);
            if (itemCodeRaw == null) return false;
            const itemCode = String(itemCodeRaw).trim();
            if (itemCode === strCode) return true;
            if (strCode !== '' && itemCode !== '' && !isNaN(strCode) && !isNaN(itemCode) && Number(strCode) === Number(itemCode)) {
                return true;
            }
            return false;
        });

        if (!found) return String(targetCode);
        const itemName = (found.name != null ? found.name : (found.SEBU_CD_NM != null ? found.SEBU_CD_NM : found.dscr));
        return itemName != null ? itemName : String(targetCode);
    };

    /**
     * Standard Tabulator editor: "list" valuesLookup helper
     * Formats options so that label is the code name (for display after selection)
     * and value is the code value.
     */
    f_dddwctl.getOptions = function (optionsMap, columnKey) {
        const list = (optionsMap && optionsMap[columnKey]) ? optionsMap[columnKey] : (Array.isArray(optionsMap) ? optionsMap : []);
        return list.map(item => {
            const code = (item.code != null ? item.code : (item.SEBU_CD != null ? item.SEBU_CD : (item.cd != null ? item.cd : ''))).toString().trim();
            const name = (item.name != null ? item.name : (item.SEBU_CD_NM != null ? item.SEBU_CD_NM : (item.dscr != null ? item.dscr : code))).toString().trim();
            return {
                label: name || code,
                value: code,
                code: code,
                name: name || code
            };
        });
    };

    /**
     * Shared 2-Column DDDW HTML & Auto-Fit Helpers
     */
    function render2ColRowHtml(code, name) {
        return `<div class="dddw-2col-row">
            <span class="dddw-col-code">${code}</span>
            <span class="dddw-col-name">${name}</span>
        </div>`;
    }

    function render1ColRowHtml(name) {
        return `<div class="dddw-2col-row">
            <span class="dddw-col-name">${name}</span>
        </div>`;
    }

    function renderHeaderHtml(codeTitle, nameTitle) {
        return `<div class="dddw-header-row">
            <span class="dddw-hdr-code">${codeTitle || '코드'}</span>
            <span class="dddw-hdr-name">${nameTitle || '명칭'}</span>
        </div>`;
    }

    function render1ColHeaderHtml(nameTitle) {
        return `<div class="dddw-header-row">
            <span class="dddw-hdr-name">${nameTitle || '명칭'}</span>
        </div>`;
    }

    function apply2ColAutoFit(container, manualWidth) {
        const headerCode = container.querySelector(".dddw-hdr-code");
        const codeBadges = container.querySelectorAll(".dddw-col-code");
        if (!headerCode || codeBadges.length === 0) return;

        if (manualWidth && typeof manualWidth === 'number' && manualWidth > 0) {
            headerCode.style.width = manualWidth + 'px';
            headerCode.style.minWidth = manualWidth + 'px';
            codeBadges.forEach(b => {
                b.style.width = manualWidth + 'px';
                b.style.minWidth = manualWidth + 'px';
            });
            return;
        }

        headerCode.style.width = "auto";
        headerCode.style.minWidth = "auto";
        let maxW = headerCode.scrollWidth || 28;
        codeBadges.forEach(b => {
            b.style.width = "auto";
            b.style.minWidth = "auto";
            const w = b.offsetWidth || b.scrollWidth;
            if (w > maxW) maxW = w;
        });
        const maxCodeW = Math.max(26, maxW + 4);
        headerCode.style.width = maxCodeW + "px";
        headerCode.style.minWidth = maxCodeW + "px";
        codeBadges.forEach(b => {
            b.style.width = maxCodeW + "px";
            b.style.minWidth = maxCodeW + "px";
        });
    }

    /**
     * Internal Branch 1: HTML <select> Component Transformation
     */
    function createSelectComponent(targetSelect, options, config) {
        config = config || {};
        const el = (typeof targetSelect === 'string') ? document.getElementById(targetSelect) : targetSelect;
        if (!el) return null;

        const cTitle = config.codeTitle || config.codeHeader || "코드";
        const nTitle = config.nameTitle || config.nameHeader || "명칭";
        const manualWidth = (typeof config.customCodeWidth === 'number') ? config.customCodeWidth : null;
        const defaultVal = (config.defaultVal != null) ? config.defaultVal : (config.defaultText != null ? config.defaultText : el.value);

        el.style.display = "none";

        let wrapper = el.nextElementSibling;
        if (!wrapper || !wrapper.classList.contains("dddw-select-custom")) {
            wrapper = document.createElement("div");
            wrapper.className = "dddw-select-custom";
            el.parentNode.insertBefore(wrapper, el.nextSibling);
        }
        wrapper.innerHTML = "";

        const btn = document.createElement("button");
        btn.type = "button";
        btn.className = "dddw-select-btn";
        btn.innerHTML = `
            <span class="dddw-select-label">선택</span>
            <i class="fa-solid fa-chevron-down dddw-select-arrow"></i>
        `;
        wrapper.appendChild(btn);

        const popup = document.createElement("div");
        popup.className = "tabulator-edit-list dddw-2col-list dddw-select-popup";
        popup.style.display = "none";
        wrapper.appendChild(popup);

        // 1. Sticky Header
        const headerWrapper = document.createElement("div");
        headerWrapper.innerHTML = renderHeaderHtml(cTitle, nTitle);
        const header = headerWrapper.firstElementChild;
        popup.appendChild(header);

        // 2. Options List (코드 기준 오름차순 정렬 보장)
        const optList = (options || []).slice();
        optList.sort((a, b) => {
            const codeA = (a.code != null ? a.code : (a.SEBU_CD != null ? a.SEBU_CD : (a.cd != null ? a.cd : ''))).toString().trim();
            const codeB = (b.code != null ? b.code : (b.SEBU_CD != null ? b.SEBU_CD : (b.cd != null ? b.cd : ''))).toString().trim();
            if (codeA === '%' || codeA === '') return -1;
            if (codeB === '%' || codeB === '') return 1;
            return codeA.localeCompare(codeB, undefined, { numeric: true, sensitivity: 'base' });
        });
        let activeItemEl = null;

        // 원본 <select> 엘리먼트의 <option> 목록 동기화 (select.value 참조 안전성 보장)
        el.innerHTML = optList.map(item => {
            const code = (item.code != null ? item.code : (item.SEBU_CD != null ? item.SEBU_CD : (item.cd != null ? item.cd : ''))).toString().trim();
            const name = (item.name != null ? item.name : (item.SEBU_CD_NM != null ? item.SEBU_CD_NM : (item.dscr != null ? item.dscr : code))).toString().trim();
            return `<option value="${code}">${code} : ${name}</option>`;
        }).join("");

        optList.forEach(item => {
            const code = (item.code != null ? item.code : (item.SEBU_CD != null ? item.SEBU_CD : (item.cd != null ? item.cd : ''))).toString().trim();
            const name = (item.name != null ? item.name : (item.SEBU_CD_NM != null ? item.SEBU_CD_NM : (item.dscr != null ? item.dscr : code))).toString().trim();

            const itemEl = document.createElement("div");
            itemEl.className = "tabulator-edit-list-item";
            itemEl.dataset.value = code;
            itemEl.dataset.name = name;
            itemEl.innerHTML = render2ColRowHtml(code, name);

            itemEl.addEventListener("click", (e) => {
                e.stopPropagation();
                selectValue(code, name, itemEl, true);
                closePopup();
            });

            popup.appendChild(itemEl);
        });

        function selectValue(code, name, itemEl, triggerChange) {
            el.value = code;
            btn.querySelector(".dddw-select-label").textContent = name ? name : code;

            popup.querySelectorAll(".tabulator-edit-list-item").forEach(it => it.classList.remove("active"));
            if (itemEl && itemEl.classList) {
                itemEl.classList.add("active");
                activeItemEl = itemEl;
            } else {
                const match = popup.querySelector(`.tabulator-edit-list-item[data-value="${code}"]`);
                if (match && match.classList) {
                    match.classList.add("active");
                    activeItemEl = match;
                }
            }

            if (triggerChange) {
                el.dispatchEvent(new Event("change", { bubbles: true }));
                if (typeof config.onSelect === 'function') {
                    config.onSelect(code, name);
                }
            }
        }

        function positionPopup() {
            const rect = btn.getBoundingClientRect();
            const margin = 8;
            const spaceBelow = Math.max(80, window.innerHeight - rect.bottom - margin);
            const spaceAbove = Math.max(80, rect.top - margin);
            const naturalHeight = Math.min(280, popup.scrollHeight || 280);

            popup.style.position = "fixed";
            popup.style.zIndex = "10050";

            if (spaceBelow < naturalHeight && spaceAbove > spaceBelow) {
                const maxH = Math.min(280, spaceAbove);
                popup.style.maxHeight = maxH + "px";
                popup.style.top = "auto";
                popup.style.bottom = (window.innerHeight - rect.top + 4) + "px";
            } else {
                const maxH = Math.min(280, spaceBelow);
                popup.style.maxHeight = maxH + "px";
                popup.style.bottom = "auto";
                popup.style.top = (rect.bottom + 4) + "px";
            }

            const popupW = popup.offsetWidth || rect.width;
            let left = rect.left;
            if (left + popupW > window.innerWidth - margin) {
                left = Math.max(margin, window.innerWidth - popupW - margin);
            }
            popup.style.left = left + "px";
            popup.style.minWidth = Math.max(rect.width, 120) + "px";
        }

        function openPopup() {
            document.querySelectorAll(".dddw-select-custom.open").forEach(w => {
                if (w !== wrapper) {
                    w.classList.remove("open");
                    const p = w.querySelector(".dddw-select-popup");
                    if (p) p.style.display = "none";
                }
            });

            wrapper.classList.add("open");
            popup.style.display = "block";
            popup.style.width = "max-content";
            popup.style.minWidth = "0px";
            apply2ColAutoFit(popup, manualWidth);
            positionPopup();
            if (activeItemEl) {
                activeItemEl.scrollIntoView({ block: "nearest" });
            }
        }

        function closePopup() {
            wrapper.classList.remove("open");
            popup.style.display = "none";
        }

        btn.addEventListener("click", (e) => {
            e.stopPropagation();
            if (btn.disabled || wrapper.classList.contains("disabled") || el.disabled) {
                return;
            }
            if (wrapper.classList.contains("open")) {
                closePopup();
            } else {
                openPopup();
            }
        });

        const outsideListener = function (e) {
            if (!wrapper.contains(e.target)) {
                closePopup();
            }
        };
        document.addEventListener("click", outsideListener);

        const scrollCloseListener = function (e) {
            if (wrapper.classList.contains("open") && e.target !== popup && !popup.contains(e.target)) {
                closePopup();
            }
        };
        window.addEventListener("scroll", scrollCloseListener, true);
        window.addEventListener("resize", scrollCloseListener);

        const initialCode = (defaultVal != null && defaultVal !== '') ? defaultVal : el.value;
        const found = optList.find(o => {
            const c = (o.code != null ? o.code : (o.SEBU_CD != null ? o.SEBU_CD : o.cd));
            return String(c).trim() === String(initialCode).trim();
        }) || optList[0];

        if (found) {
            const code = (found.code != null ? found.code : (found.SEBU_CD != null ? found.SEBU_CD : (found.cd != null ? found.cd : ''))).toString().trim();
            const name = (found.name != null ? found.name : (found.SEBU_CD_NM != null ? found.SEBU_CD_NM : (found.dscr != null ? found.dscr : code))).toString().trim();
            selectValue(code, name, null, false);
        }

        return wrapper;
    }

    /**
     * Internal Branch 2: Tabulator Inline List Editor Formatter
     */
    function createTabulatorFormatter(customCodeWidth, codeTitle, nameTitle) {
        let manualWidth = null;
        let cTitle = "코드";
        let nTitle = "명칭";

        if (typeof customCodeWidth === 'number' && customCodeWidth > 0) {
            manualWidth = customCodeWidth;
            if (codeTitle) cTitle = codeTitle;
            if (nameTitle) nTitle = nameTitle;
        } else if (typeof customCodeWidth === 'string') {
            cTitle = customCodeWidth;
            if (typeof codeTitle === 'string') nTitle = codeTitle;
        } else {
            if (codeTitle) cTitle = codeTitle;
            if (nameTitle) nTitle = nameTitle;
        }

        return function (label, value, item, element) {
            const code = (item && item.code != null) ? item.code : value;
            const name = (item && item.name != null) ? item.name : label;

            setTimeout(() => {
                if (element && element.parentElement) {
                    const listEl = element.parentElement;
                    listEl.classList.add('dddw-2col-list');

                    // 1. Insert sticky header row if not present
                    let header = listEl.querySelector('.dddw-header-row');
                    if (!header) {
                        const headerWrapper = document.createElement('div');
                        headerWrapper.innerHTML = renderHeaderHtml(cTitle, nTitle);
                        header = headerWrapper.firstElementChild;
                        listEl.insertBefore(header, listEl.firstChild);
                    }

                    // 2. Auto-fit column widths dynamically based on the longest code badge in this list
                    if (!listEl.dataset.autoFitted) {
                        listEl.dataset.autoFitted = "true";
                        listEl.style.minWidth = "0px";
                        listEl.style.width = "max-content";

                        const runAutoFit = () => apply2ColAutoFit(listEl, manualWidth);
                        runAutoFit();
                        requestAnimationFrame(runAutoFit);
                    }
                }
            }, 0);

            return render2ColRowHtml(code, name);
        };
    }

    /**
     * Internal Branch 3: Tabulator Inline 1-Column List Editor Formatter (Label-only with DDDW style)
     */
    function createTabulator1ColFormatter(nameTitle) {
        const nTitle = nameTitle || "명칭";

        return function (label, value, item, element) {
            const name = (item && item.label != null)
                ? item.label
                : ((item && item.name != null) ? item.name : (label != null ? label : value));

            setTimeout(() => {
                if (element && element.parentElement) {
                    const listEl = element.parentElement;
                    listEl.classList.add('dddw-2col-list', 'dddw-1col-list');

                    let header = listEl.querySelector('.dddw-header-row');
                    if (!header) {
                        const headerWrapper = document.createElement('div');
                        headerWrapper.innerHTML = render1ColHeaderHtml(nTitle);
                        header = headerWrapper.firstElementChild;
                        listEl.insertBefore(header, listEl.firstChild);
                    }

                    if (!listEl.dataset.autoFitted) {
                        listEl.dataset.autoFitted = "true";
                        listEl.style.width = "max-content";
                    }
                }
            }, 0);

            return render1ColRowHtml(name != null ? name : "");
        };
    }

    /**
     * Unified 2-Column DDDW Formatter & Component Converter (Development Guide Rule 6)
     * Automatically branches based on input arguments:
     *
     * Branch 1: HTML Element or Select ID (Filter bar custom 2-column widget)
     *   f_dddwctl.get2ColItemFormatter(selectElementOrId, options, config)
     *
     * Branch 2: Tabulator editorParams itemFormatter (Grid inline editor callback)
     *   f_dddwctl.get2ColItemFormatter([codeWidth], [codeTitle], [nameTitle])
     *
     * @param {HTMLElement|string|number} arg1 Target select element, select ID, codeWidth, or codeTitle
     * @param {Array|string} [arg2] Options array (for select) or codeTitle/nameTitle (for Tabulator)
     * @param {Object|string} [arg3] Config object (for select) or nameTitle (for Tabulator)
     * @returns {HTMLElement|function} Created custom select wrapper OR Tabulator itemFormatter callback
     */
    f_dddwctl.get2ColItemFormatter = function (arg1, arg2, arg3) {
        const isElement = arg1 && (arg1.nodeType === 1 || (typeof HTMLElement !== 'undefined' && arg1 instanceof HTMLElement));
        const isSelectId = typeof arg1 === 'string' && (Array.isArray(arg2) || (typeof document !== 'undefined' && document.getElementById(arg1) && document.getElementById(arg1).tagName === 'SELECT'));

        if (isElement || isSelectId) {
            if (arg2 && !Array.isArray(arg2) && Array.isArray(arg2.options)) {
                const config = Object.assign({}, arg2);
                const options = arg2.options;
                delete config.options;
                return createSelectComponent(arg1, options, config);
            }
            return createSelectComponent(arg1, arg2, arg3);
        }

        return createTabulatorFormatter(arg1, arg2, arg3);
    };

    /**
     * 1-Column Label-Only List Editor Formatter (reuses DDDW dropdown styling without code badge)
     *
     * @param {string} [nameTitle='명칭'] Sticky header title
     * @returns {function} Tabulator itemFormatter callback
     */
    f_dddwctl.get1ColItemFormatter = function (nameTitle) {
        return createTabulator1ColFormatter(nameTitle);
    };

    // Global Alias for backward compatibility
    f_dddwctl.create2ColSelect = f_dddwctl.get2ColItemFormatter;

    /**
     * Backward-compatible alias for retrieving DDDW dropdown lists
     */
    f_dddwctl.getDropdownList = function (dddwId, corpGr, seq, addWhere, addOrderBy) {
        return f_dddwctl(dddwId, corpGr, '', seq || 1, addWhere || '', addOrderBy || '');
    };

    // Expose to global window scope
    global.f_dddwctl = f_dddwctl;

    // Backward-compatible global alias for loadDddwOptions
    global.loadDddwOptions = function (selectId, dddwId, seq, addWhere, addOrderBy, defaultVal) {
        return f_dddwctl.loadOptions(selectId, dddwId, seq, addWhere, addOrderBy, defaultVal);
    };

})(typeof window !== 'undefined' ? window : this);
