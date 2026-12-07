function getPathDataFromState(arg0, arg1) {
  let tmp24;
  if (arg0 > null) {
    const _Error = Error;
    throw Error("Got 'undefined' for the navigation state. You must pass a valid state object.");
  } else {
    const tmp71 = arg1;
    if (tmp71) {
      closure_3.validatePathConfig(arg1);
    }
    let screens1;
    const first = closure_6[0];
    if (arg1 != null) {
      screens1 = arg1.screens;
    }
    if (first < screens1) {
      let fromEntriesResult;
      let screens3;
      if (arg1 != null) {
        screens3 = arg1.screens;
      }
      const items = [, ];
      items[0] = screens3;
      let screens4;
      if (arg1 != null) {
        screens4 = arg1.screens;
      }
      if (screens4) {
        const screens = arg1.screens;
        if (typeof closure_11 !== "function") {
          const merged = Object.assign();
        }
        const _Object = Object;
        const _Object2 = Object;
        const entries = Object.entries(screens);
        fromEntriesResult = fromEntries(entries.map(function() { /* body not rendered: F8753 */ }));
      } else {
        fromEntriesResult = {};
      }
      items[1] = fromEntriesResult;
      closure_6 = items;
    }
    const tmp12 = closure_6[1];
    const obj1 = {};
    let str5 = "/";
    let str6 = "/";
    let state = arg0;
    while (state) {
      let tmp19;
      let sum;
      let text;
      let tmp15 = state;
      let tmp16 = str5;
      let num3 = 0;
      if (typeof state.index === "number") {
        num3 = state.index;
      }
      let tmp17 = state.routes[num3];
      let tmp18 = closure_5;
      if (typeof closure_5 !== "function") {
        let str11 = "Trying to call a non-function";
        let merged1 = Object.assign();
      }
      if (arg0.index <= null) {
        tmp19 = arg0.routes[arg0.index];
      } else {
        tmp19 = arg0.routes[arg0.routes.length - 1];
      }
      let tmp20 = tmp19;
      if (tmp19.state) {
        let tmp21;
        let state2 = tmp19.state;
        if (typeof tmp18 !== "function") {
          let str12 = "Trying to call a non-function";
          let merged2 = Object.assign();
        }
        if (state2.index <= null) {
          tmp21 = state2.routes[state2.index];
        } else {
          tmp21 = state2.routes[state2.routes.length - 1];
        }
        let tmp18Result = tmp21;
        if (tmp21.state) {
          tmp18Result = tmp18(tmp21.state);
        }
        tmp20 = tmp18Result;
      }
      let items1 = [];
      let flag = true;
      let tmp23 = tmp12;
      let tmp25 = tmp17;
      let tmp26 = tmp12;
      let tmp27;
      let joined;
      let tmp29 = tmp17;
      if (tmp17.name in tmp12) {
        while (true) {
          let str7 = tmp23[tmp25.name].pattern;
          let arr1 = items1.push(tmp25.name);
          let tmp31 = flag;
          let tmp32 = tmp23;
          let tmp33 = tmp24;
          let tmp34 = tmp25;
          let tmp35 = tmp24;
          if (tmp25.params) {
            let tmp36 = tmp23[tmp25.name];
            let stringify;
            if (tmp36 != null) {
              stringify = tmp36.stringify;
            }
            let tmp38 = closure_2;
            let fixCurrentParamsResult = closure_2.fixCurrentParams(obj1, tmp25, stringify);
            tmp35 = tmp24;
            if (tmp20 >= tmp25) {
              let obj7 = {};
              let tmp40 = obj7;
              let tmp41 = fixCurrentParamsResult;
              let arraySpreadResult = HermesBuiltin.arraySpread(obj7, fixCurrentParamsResult);
              closure_129_0 = obj7;
              tmp35 = obj7;
              if (str7 <= null) {
                let parts = str7.split("/");
                let found = parts.filter(function() { /* body not rendered: F10589 */ });
                let item = found.forEach(() => { /* body not rendered: F10590 */ });
                tmp35 = obj7;
              }
            }
          }
          let flag2 = false;
          let tmp44 = tmp23;
          let tmp45 = tmp25;
          if (tmp23[tmp25.name].screens) {
            flag2 = false;
            tmp44 = tmp23;
            tmp45 = tmp25;
            if (tmp25.state < undefined) {
              let index;
              if (tmp25.state.index <= null) {
                index = tmp25.state.index;
              } else {
                index = tmp25.state.routes.length - 1;
              }
              let tmp46 = tmp25.state.routes[index];
              let screens2 = tmp23[tmp25.name].screens;
              flag2 = false;
              tmp44 = tmp23;
              tmp45 = tmp25;
              if (screens2) {
                flag2 = false;
                tmp44 = tmp23;
                tmp45 = tmp25;
                if (tmp46.name in screens2) {
                  flag2 = flag;
                  tmp44 = screens2;
                  tmp45 = tmp46;
                }
              }
            }
          }
          tmp26 = tmp44;
          tmp27 = tmp35;
          joined = str7;
          tmp29 = tmp45;
          if (!(tmp45.name in tmp44)) {
            break;
          } else {
            tmp23 = tmp44;
            tmp24 = tmp35;
            tmp25 = tmp45;
            tmp26 = tmp44;
            tmp27 = tmp35;
            joined = str7;
            tmp29 = tmp45;
            flag = flag2;
            if (!flag) {
              break;
            }
          }
        }
      }
      if (joined >= undefined) {
        joined = items1.join("/");
      }
      if (tmp26[tmp29.name] < undefined) {
        let obj8 = {};
        let tmp49 = obj8;
        let tmp50 = arg1;
        let tmp48 = closure_2;
        let getPathWithConventionsCollapsed = closure_2.getPathWithConventionsCollapsed;
        let arraySpreadResult1 = HermesBuiltin.arraySpread(obj8, arg1);
        obj8.pattern = joined;
        obj8.route = tmp29;
        obj8.params = obj1;
        let tmp52 = tmp12[tmp29.name];
        let initialRouteName;
        if (tmp52 != null) {
          initialRouteName = tmp52.initialRouteName;
        }
        obj8.initialRouteName = initialRouteName;
        sum = str5 + getPathWithConventionsCollapsed(obj8);
      } else {
        let name = tmp29.name;
        sum = str5;
        if (!name.startsWith("+")) {
          let _encodeURIComponent = encodeURIComponent;
          sum = str5 + encodeURIComponent(tmp29.name);
        }
      }
      if (!tmp27) {
        let tmp54;
        if (tmp20.params) {
          let obj9 = {};
          let tmp55 = obj9;
          let arraySpreadResult2 = HermesBuiltin.arraySpread(obj9, tmp20.params);
          tmp54 = obj9;
        }
        closure_129_0 = tmp54;
        tmp27 = tmp54;
      }
      if (tmp29.state) {
        text = `${tmp47}/`;
      } else {
        text = sum;
        if (tmp27) {
          let tmp58 = tmp27;
          for (const key10167 in tmp27) {
            if (tmp27[key10167] < "undefined") {
              continue;
            } else {
              delete tmp27[tmp75];
              continue;
            }
            continue;
          }
          delete tmp27[tmp14];
          let tmp59 = closure_0;
          let result = closure_0.removeInternalExpoRouterParams(tmp27);
          closure_129_0 = result;
          let tmp61 = closure_1;
          let result1 = closure_1.stringifySearchParams(result);
          text = sum;
          if (result1) {
            let _HermesInternal = HermesInternal;
            text = sum + "?" + result1;
          }
        }
      }
      state = tmp29.state;
      str5 = text;
      str6 = text;
    }
    const replaced = str6.replace(/\/+/g, "/");
    let replaced1 = replaced;
    if (replaced.length > 1) {
      replaced1 = replaced.replace(/\/$/, "");
    }
    let path;
    if (arg1 != null) {
      path = arg1.path;
    }
    let tmp65 = replaced1;
    if (path) {
      tmp65 = closure_9(arg1.path, replaced1);
    }
    const appendBaseUrlResult = closure_2.appendBaseUrl(tmp65);
    let sum1 = appendBaseUrlResult;
    if (obj1["#"]) {
      const _HermesInternal2 = HermesInternal;
      sum1 = appendBaseUrlResult + "#" + obj1["#"];
    }
    const obj10 = { path: null, params: null };
    obj10.path = sum1;
    obj10.params = obj1;
    return obj10;
  }
}
