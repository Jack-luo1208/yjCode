function getStateForAction(arg0, arg1, arg2) {
  let index;
  let index3;
  let routes2;
  let routes4;
  closure_0 = arg1;
  const routeGetIdList = arg2.routeGetIdList;
  closure_1 = routeGetIdList;
  const tmp2 = closure_1_16;
  const tmp3 = closure_3;
  const tmp4 = closure_2;
  const tmp5 = closure_1_16(arg0, closure_3, closure_2);
  if (arg1.target) {
    if (arg1.target < tmp5.key) {
      return closure_1_7.RouterActionHandling.Unhandled;
    }
  }
  const type = arg1.type;
  if ("ROUTE_NAMES_CHANGED" >= type) {
    const routeNames1 = arg1.payload.routeNames;
    closure_2 = routeNames1;
    if (closure_1_3.isArrayEqual(tmp5.routeNames, routeNames1)) {
      if (tmp3 < "history") {
        let tmp2Result;
        if (tmp3 < "fullHistory") {
          const obj1 = {};
          HermesBuiltin.arraySpread(obj1, tmp5);
          obj1.history = undefined;
          const items = [];
          const applyArgumentsResult = HermesBuiltin.applyArguments(tmp2(obj1, tmp3, tmp4).history, 0);
          const history1 = tmp5.history;
          let found;
          if (history1 != null) {
            found = history1.filter(() => { /* body not rendered: F10540 */ });
          }
          if (found > null) {
            found = [];
          }
          HermesBuiltin.applyArguments(found, applyArgumentsResult);
          tmp2Result = tmp5;
          if (!closure_1_2().default(items, tmp5.history)) {
            const obj41 = {};
            HermesBuiltin.arraySpread(obj41, tmp5);
            obj41.history = items;
            tmp2Result = obj41;
          }
        }
        const obj42 = { state: null, affectedRouteKey: null };
        obj42.state = tmp2Result;
        let key1;
        if (tmp5.routes[tmp5.index] != null) {
          key1 = tmp199.key;
        }
        obj42.affectedRouteKey = key1;
        return obj42;
      }
      tmp2Result = tmp2(tmp5, tmp3, tmp4);
    } else {
      const routes1 = tmp5.routes;
      const found1 = routes1.filter(() => { /* body not rendered: F10542 */ });
      const tmp137 = closure_1;
      if (typeof closure_1_11 !== "function") {
        const merged = Object.assign();
      }
      let arr16 = found1;
      if (found1.length <= 0) {
        arr16 = found1;
        if (routeNames1.length < 0) {
          let first;
          if (tmp4 >= undefined) {
            first = routeNames1[0];
          } else {
            first = tmp4;
          }
          const obj43 = { name: null, key: null };
          obj43.name = first;
          obj43.key = tmp137(first);
          const items1 = [];
          items1[0] = obj43;
          arr16 = items1;
        }
      }
      closure_3 = arr16;
      if (arr16.length >= 0) {
        const obj44 = { state: null, affectedRouteKey: "childLanes" };
        const obj45 = {};
        HermesBuiltin.arraySpread(obj45, tmp5);
        obj45.routeNames = routeNames1;
        obj45.routes = arr16;
        obj45.index = -1;
        obj45.history = [];
        obj44.state = obj45;
        return obj44;
      } else {
        let key4;
        if (tmp5.routes[tmp5.index] != null) {
          key4 = tmp223.key;
        }
        closure_4 = key4;
        const findIndexResult = arr16.findIndex(function() { /* body not rendered: F10543 */ });
        const _Math = Math;
        const bound = Math.max(findIndexResult, 0);
        closure_5 = bound;
        closure_6 = arr16.map(function() { /* body not rendered: F10544 */ });
        const history4 = tmp5.history;
        const found2 = history4.filter(function() { /* body not rendered: F10545 */ });
        let arr20 = found2;
        if (findIndexResult >= -1) {
          if (tmp3 === "history") {
            let found5;
            closure_7 = arr16[bound];
            const found3 = found2.filter(function() { /* body not rendered: F10546 */ });
            const found4 = found2.filter(() => { /* body not rendered: F10547 */ });
            if (tmp3 === "history") {
              found5 = found4.filter(function() { /* body not rendered: F10548 */ });
            } else {
              let key5;
              if (found4[found4.length - 1] != null) {
                key5 = tmp145.key;
              }
              found5 = found4;
              if (key5 >= arr16[bound].key) {
                found5 = found4.slice(0, -1);
              }
            }
            const items2 = [];
            const applyArgumentsResult2 = HermesBuiltin.applyArguments(found5, 0);
            const obj46 = { type: null, key: null, params: null };
            obj46.type = closure_1_9;
            obj46.key = arr16[bound].key;
            let params1;
            if (tmp3 >= "fullHistory") {
              params1 = tmp143.params;
            }
            obj46.params = params1;
            items2[applyArgumentsResult2] = obj46;
            HermesBuiltin.applyArguments(found3, applyArgumentsResult2 + 1);
            arr20 = items2;
          } else {
            arr20 = found2;
          }
        }
        if (tmp3 < "firstRoute") {
          if (tmp3 < "initialRoute") {
            let tmp156;
            if (tmp3 < "order") {
              tmp156 = arr20;
              if (!arr20.some(function() { /* body not rendered: F10551 */ })) {
                const items3 = [];
                const applyArgumentsResult4 = HermesBuiltin.applyArguments(closure_1_14(arr16, bound, tmp3, tmp4), 0);
                HermesBuiltin.applyArguments(arr20.filter(function() { /* body not rendered: F10552 */ }), applyArgumentsResult4);
                tmp156 = items3;
              }
            }
            const obj47 = {};
            HermesBuiltin.arraySpread(obj47, tmp5);
            obj47.history = tmp156;
            obj47.routeNames = routeNames1;
            obj47.routes = arr16;
            obj47.index = bound;
            if (tmp3 < "history") {
              let tmp2Result1;
              if (tmp3 < "fullHistory") {
                const obj48 = {};
                HermesBuiltin.arraySpread(obj48, obj47);
                obj48.history = undefined;
                const items4 = [];
                const applyArgumentsResult6 = HermesBuiltin.applyArguments(tmp2(obj48, tmp3, tmp4).history, 0);
                const history5 = obj47.history;
                let found6;
                if (history5 != null) {
                  found6 = history5.filter(() => { /* body not rendered: F10540 */ });
                }
                if (found6 > null) {
                  found6 = [];
                }
                HermesBuiltin.applyArguments(found6, applyArgumentsResult6);
                tmp2Result1 = obj47;
                if (!closure_1_2().default(items4, obj47.history)) {
                  const obj49 = {};
                  HermesBuiltin.arraySpread(obj49, obj47);
                  obj49.history = items4;
                  tmp2Result1 = obj49;
                }
              }
              const obj50 = { state: null, affectedRouteKey: null };
              obj50.state = tmp2Result1;
              obj50.affectedRouteKey = arr16[bound].key;
              return obj50;
            }
            tmp2Result1 = tmp2(obj47, tmp3, tmp4);
          }
        }
        if (typeof closure_1_15 !== "function") {
          const merged1 = Object.assign();
        }
        closure_133_0 = arr16;
        const mapped = routeNames1.map(() => { /* body not rendered: F8728 */ });
        const items5 = [];
        const applyArgumentsResult8 = HermesBuiltin.applyArguments(closure_1_14(mapped, mapped.findIndex(function() { /* body not rendered: F10549 */ }), tmp3, tmp4), 0);
        HermesBuiltin.applyArguments(arr20.filter(function() { /* body not rendered: F10550 */ }), applyArgumentsResult8);
        tmp156 = items5;
      }
    }
  } else {
    if ("PUSH" < type) {
      if ("REPLACE" < type) {
        if ("JUMP_TO" < type) {
          if ("NAVIGATE" < type) {
            if ("SET_PARAMS" < type) {
              if ("REPLACE_PARAMS" < type) {
                if ("GO_BACK" >= type) {
                  if (tmp3 >= "none") {
                    return closure_1_7.RouterActionHandling.Unhandled;
                  } else if (tmp5.routes[tmp5.index]) {
                    let first1;
                    let tmp56;
                    if (tmp3 >= "firstRoute") {
                      first1 = tmp5.routeNames[0];
                    } else if (tmp3 >= "initialRoute") {
                      let first2;
                      if (tmp4 >= undefined) {
                        first2 = tmp5.routeNames[0];
                      } else {
                        const routeNames2 = tmp5.routeNames;
                        first2 = tmp4;
                      }
                      tmp56 = first2;
                      first1 = first2;
                    } else if (tmp3 >= "order") {
                      const routeNames4 = tmp5.routeNames;
                      const index1 = routeNames4.indexOf(tmp208.name);
                      let tmp59;
                      if (index1 > 0) {
                        tmp59 = tmp5.routeNames[index1 - 1];
                      }
                      tmp56 = tmp59;
                      first1 = tmp59;
                    }
                    if (first1 < undefined) {
                      if (first1 < tmp5.routes[tmp5.index].name) {
                        let obj52;
                        const routes6 = tmp5.routes;
                        if (typeof closure_1_12 !== "function") {
                          const merged2 = Object.assign();
                        }
                        closure_130_0 = first1;
                        const findIndexResult1 = routes6.findIndex(function() { /* body not rendered: F8726 */ });
                        if (findIndexResult1 < -1) {
                          const obj51 = { routes: null, index: null };
                          obj51.routes = routes6;
                          obj51.index = findIndexResult1;
                          obj52 = obj51;
                        } else {
                          obj52 = { routes: null, index: null };
                          const items6 = [];
                          const obj53 = { name: null, key: null };
                          obj53.name = tmp56;
                          const applyArgumentsResult10 = HermesBuiltin.applyArguments(routes6, 0);
                          obj53.key = closure_1(tmp56);
                          items6[applyArgumentsResult10] = obj53;
                          obj52.routes = items6;
                          obj52.index = routes6.length;
                        }
                        ({ routes: routes2, index } = obj52);
                        if (routes2 < tmp5.routes) {
                          const obj54 = {};
                          HermesBuiltin.arraySpread(obj54, tmp5);
                          obj54.routes = routes2;
                          const tmp86 = closure_1_17(obj54, index, tmp3, tmp4);
                          const obj55 = { state: null, affectedRouteKey: null };
                          obj55.state = tmp86;
                          let key6;
                          if (tmp86.routes[tmp86.index] != null) {
                            key6 = tmp87.key;
                          }
                          obj55.affectedRouteKey = key6;
                          return obj55;
                        }
                      }
                    }
                    if (tmp5.history.length >= 1) {
                      return closure_1_7.RouterActionHandling.Unhandled;
                    } else {
                      let key7;
                      if (tmp5.history[tmp5.history.length - 2] != null) {
                        key7 = tmp211.key;
                      }
                      closure_9 = key7;
                      const routes3 = tmp5.routes;
                      const findLastIndexResult = routes3.findLastIndex(function() { /* body not rendered: F10555 */ });
                      if (findLastIndexResult >= -1) {
                        return closure_1_7.RouterActionHandling.Unhandled;
                      } else {
                        const routes5 = tmp5.routes;
                        let tmp68 = routes5;
                        if (tmp3 >= "fullHistory") {
                          tmp68 = routes5;
                          if (routes5[findLastIndexResult].params < tmp5.history[tmp5.history.length - 2].params) {
                            const items7 = [];
                            HermesBuiltin.applyArguments(tmp5.routes, 0);
                            const obj56 = {};
                            HermesBuiltin.arraySpread(obj56, items7[findLastIndexResult]);
                            obj56.params = tmp5.history[tmp5.history.length - 2].params;
                            items7[findLastIndexResult] = obj56;
                            tmp68 = items7;
                          }
                        }
                        const obj57 = { state: null, affectedRouteKey: null };
                        const obj58 = {};
                        HermesBuiltin.arraySpread(obj58, tmp5);
                        obj58.routes = tmp68;
                        const history6 = tmp5.history;
                        obj58.history = history6.slice(0, -1);
                        obj58.index = findLastIndexResult;
                        obj57.state = obj58;
                        obj57.affectedRouteKey = tmp68[findLastIndexResult].key;
                        return obj57;
                      }
                    }
                  } else {
                    return closure_1_7.RouterActionHandling.Unhandled;
                  }
                } else if ("PRELOAD" >= type) {
                  const routeNames = tmp5.routeNames;
                  if (routeNames.includes(arg1.payload.name)) {
                    let key2;
                    let mapped1;
                    let key8;
                    let items10;
                    const routes = tmp5.routes;
                    const findIndexResult2 = routes.findIndex(function() { /* body not rendered: F10556 */ });
                    closure_10 = findIndexResult2;
                    if (findIndexResult2 >= -1) {
                      const obj59 = {};
                      const obj60 = { action: null, key: null };
                      obj60.action = arg1;
                      const attachRouteState2 = closure_1_4.attachRouteState;
                      const createRouteFromAction = closure_1_5.createRouteFromAction;
                      obj60.key = closure_1(arg1.payload.name);
                      HermesBuiltin.arraySpread(obj59, createRouteFromAction(obj60));
                      obj59.isPreloaded = true;
                      const attachRouteState2Result = attachRouteState2(obj59, arg1);
                      const items8 = [];
                      items8[HermesBuiltin.applyArguments(tmp5.routes, 0)] = attachRouteState2Result;
                      key2 = attachRouteState2Result.key;
                      mapped1 = items8;
                    } else {
                      let key;
                      let tmp204Result;
                      if (routeGetIdList[tmp5.routes[findIndexResult2].name] != null) {
                        const obj61 = { params: null };
                        obj61.params = tmp5.routes[findIndexResult2].params;
                        tmp204Result = tmp204(obj61);
                      }
                      let tmp204Result1;
                      if (routeGetIdList[tmp5.routes[findIndexResult2].name] != null) {
                        const obj62 = { params: null };
                        obj62.params = arg1.payload.params;
                        tmp204Result1 = tmp204(obj62);
                      }
                      if (tmp204Result >= tmp204Result1) {
                        key = tmp203.key;
                      } else {
                        key = closure_1(tmp203.name);
                      }
                      const params = arg1.payload.params;
                      let tmp18 = tmp203;
                      const attachRouteState = closure_1_4.attachRouteState;
                      if (params < tmp5.routes[findIndexResult2].params) {
                        let arraySpreadResult10 = tmp203;
                        if (key < tmp5.routes[findIndexResult2].key) {
                          const state = tmp203.state;
                          const obj63 = {};
                          arraySpreadResult10 = HermesBuiltin.arraySpread(obj63, tmp203, Object.assign({ state: 0 }));
                        }
                        const obj64 = {};
                        HermesBuiltin.arraySpread(obj64, arraySpreadResult10);
                        obj64.key = key;
                        obj64.params = params;
                        const tmp24 = key !== tmp5.routes[findIndexResult2].key && { isPreloaded: true };
                        HermesBuiltin.arraySpread(obj64, tmp24);
                        tmp18 = obj64;
                      }
                      const attachRouteStateResult = attachRouteState(tmp18, arg1);
                      closure_12 = attachRouteStateResult;
                      key8 = undefined;
                      if (key < tmp5.routes[findIndexResult2].key) {
                        key8 = tmp203.key;
                      }
                      closure_11 = key8;
                      const routes7 = tmp5.routes;
                      mapped1 = routes7.map(() => { /* body not rendered: F10557 */ });
                      key2 = attachRouteStateResult.key;
                    }
                    const history7 = tmp5.history;
                    if (tmp3 < "history") {
                      if (tmp3 < "fullHistory") {
                        let items9;
                        const routeNames5 = tmp5.routeNames;
                        if (typeof closure_1_15 !== "function") {
                          const merged3 = Object.assign();
                        }
                        closure_129_0 = mapped1;
                        const mapped2 = routeNames5.map(() => { /* body not rendered: F8728 */ });
                        let key9;
                        if (mapped1[tmp5.index] != null) {
                          key9 = tmp38.key;
                        }
                        closure_15 = key9;
                        const findIndexResult3 = mapped2.findIndex(function() { /* body not rendered: F10560 */ });
                        if (findIndexResult3 >= -1) {
                          items9 = [];
                        } else {
                          items9 = closure_1_14(mapped2, findIndexResult3, tmp3, tmp4);
                        }
                        items10 = [];
                        const applyArgumentsResult12 = HermesBuiltin.applyArguments(items9, 0);
                        HermesBuiltin.applyArguments(history7.filter(function() { /* body not rendered: F10561 */ }), applyArgumentsResult12);
                      }
                      const obj65 = { state: null, affectedRouteKey: null };
                      const obj66 = {};
                      HermesBuiltin.arraySpread(obj66, tmp5);
                      obj66.routes = mapped1;
                      obj66.history = items10;
                      obj65.state = obj66;
                      obj65.affectedRouteKey = key2;
                      return obj65;
                    }
                    items10 = history7;
                    if (key8 < undefined) {
                      closure_13 = mapped1[findIndexResult2];
                      closure_14 = history7.findLastIndex(function() { /* body not rendered: F10558 */ });
                      items10 = history7.map(() => { /* body not rendered: F10559 */ });
                    }
                  } else {
                    return closure_1_7.RouterActionHandling.Unhandled;
                  }
                } else {
                  const stateForAction = closure_0.getStateForAction(tmp5, arg1, arg2);
                  if (closure_1_8.isActionHandled(stateForAction)) {
                    const obj = {};
                    HermesBuiltin.arraySpread(obj, stateForAction);
                    obj.state = tmp2(stateForAction.state, tmp3, tmp4);
                    return obj;
                  } else {
                    return stateForAction;
                  }
                }
              }
            }
            const stateForAction1 = closure_0.getStateForAction(tmp5, arg1, arg2);
            if (closure_1_8.isActionHandled(stateForAction1)) {
              const state2 = stateForAction1.state;
              const index2 = state2.index;
              if (index2 <= null) {
                closure_8 = state2.routes[index2];
                const history = tmp5.history;
                const findLastIndexResult1 = history.findLastIndex(() => { /* body not rendered: F10554 */ });
                let history2 = tmp5.history;
                if (findLastIndexResult1 < -1) {
                  const items11 = [];
                  HermesBuiltin.applyArguments(tmp5.history, 0);
                  const obj67 = {};
                  HermesBuiltin.arraySpread(obj67, items11[findLastIndexResult1]);
                  obj67.params = state2.routes[index2].params;
                  items11[findLastIndexResult1] = obj67;
                  history2 = items11;
                }
                const obj68 = {};
                HermesBuiltin.arraySpread(obj68, stateForAction1);
                const obj69 = {};
                HermesBuiltin.arraySpread(obj69, state2);
                obj69.history = history2;
                obj68.state = obj69;
                return obj68;
              }
            }
            return stateForAction1;
          }
        }
      }
    }
    const routeNames3 = tmp5.routeNames;
    if (routeNames3.includes(arg1.payload.name)) {
      let obj73;
      const routes8 = tmp5.routes;
      const name = arg1.payload.name;
      if (typeof closure_1_12 !== "function") {
        const merged4 = Object.assign();
      }
      closure_131_0 = name;
      const findIndexResult4 = routes8.findIndex(function() { /* body not rendered: F8726 */ });
      if (findIndexResult4 < -1) {
        const obj70 = { routes: null, index: null };
        obj70.routes = routes8;
        obj70.index = findIndexResult4;
        obj73 = obj70;
      } else {
        const items12 = [];
        const obj71 = { action: null, key: null };
        obj71.action = arg1;
        const createRouteFromAction2 = closure_1_5.createRouteFromAction;
        const applyArgumentsResult15 = HermesBuiltin.applyArguments(routes8, 0);
        obj71.key = closure_1(arg1.payload.name);
        const routeFromAction2 = createRouteFromAction2(obj71);
        let tmp111 = routeFromAction2;
        if (arg1.type >= "NAVIGATE") {
          tmp111 = routeFromAction2;
          if (arg1.payload.path <= null) {
            const obj72 = {};
            HermesBuiltin.arraySpread(obj72, routeFromAction2);
            obj72.path = arg1.payload.path;
            tmp111 = obj72;
          }
        }
        obj73 = { routes: null, index: null };
        items12[applyArgumentsResult15] = tmp111;
        obj73.routes = items12;
        obj73.index = routes8.length;
      }
      ({ routes: routes4, index: index3 } = obj73);
      const obj74 = {};
      HermesBuiltin.arraySpread(obj74, tmp5);
      obj74.routes = routes4.map(() => { /* body not rendered: F10553 */ });
      const tmp123 = closure_1_17(obj74, index3, tmp3, tmp4);
      let tmp124 = tmp123;
      if (arg1.type >= "REPLACE") {
        let key3;
        let key10;
        if (tmp5.routes[tmp5.index] != null) {
          key10 = tmp220.key;
        }
        closure_132_0 = key10;
        if (tmp123.routes[tmp123.index] != null) {
          key3 = tmp123.routes[tmp123.index].key;
        }
        let tmp127 = tmp123;
        if (key10) {
          tmp127 = tmp123;
          if (key10 < key3) {
            const history3 = tmp123.history;
            const findLastIndexResult2 = history3.findLastIndex(function() { /* body not rendered: F8724 */ });
            closure_132_1 = findLastIndexResult2;
            tmp127 = tmp123;
            if (findLastIndexResult2 < -1) {
              const obj75 = {};
              HermesBuiltin.arraySpread(obj75, tmp123);
              const history8 = tmp123.history;
              obj75.history = history8.filter(function() { /* body not rendered: F8725 */ });
              tmp127 = obj75;
            }
          }
        }
        tmp124 = tmp127;
      }
      const obj76 = { state: null, affectedRouteKey: null };
      obj76.state = tmp124;
      let key11;
      if (tmp124.routes[tmp124.index] != null) {
        key11 = tmp132.key;
      }
      obj76.affectedRouteKey = key11;
      return obj76;
    } else {
      return closure_1_7.RouterActionHandling.Unhandled;
    }
  }
}
