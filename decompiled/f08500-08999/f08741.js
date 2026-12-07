function getStateForAction(arg0, arg1, arg2) {
  let activeRoutes;
  let applyArgumentsResult;
  let arr6;
  let attachRouteState2;
  let attachRouteState2Result;
  let attachRouteStateResult1;
  let diff;
  let findLastResult;
  let findLastResult1;
  let fn;
  let fn2;
  let fn3;
  let fn4;
  let fn5;
  let fn6;
  let found3;
  let found4;
  let found5;
  let hasItem;
  let items;
  let items1;
  let iter;
  let key;
  let nextResult;
  let obj47;
  let obj48;
  let obj49;
  let obj50;
  let obj51;
  let obj52;
  let obj53;
  let obj54;
  let params2;
  let params3;
  let path;
  let path1;
  let path2;
  let path3;
  let preloadedRoutes;
  let push;
  let push2;
  let push3;
  let routeNames;
  let someResult;
  let tmp110;
  let tmp62;
  let tmp62Result;
  let tmp64;
  let tmp66;
  let tmp67;
  let tmp71;
  let tmp83;
  let tmp94;
  closure_129_0 = arg1;
  ({ activeRoutes, preloadedRoutes } = closure_2_4(arg0));
  const tmp2 = closure_2_4(arg0);
  switch (arg1.type) {
    case "ROUTE_NAMES_CHANGED":
    {
      const routeNames2 = arg1.payload.routeNames;
      closure_129_1 = routeNames2;
      if (closure_2_0.isArrayEqual(arg0.routeNames, routeNames2)) {
        const obj1 = { state: null, affectedRouteKey: null };
        obj1.state = arg0;
        let key1;
        if (activeRoutes[arg0.index] != null) {
          key1 = tmp141.key;
        }
        obj1.affectedRouteKey = key1;
        return obj1;
      } else {
        const found = activeRoutes.filter(function() { /* body not rendered: F10566 */ });
        const found1 = preloadedRoutes.filter(function() { /* body not rendered: F10567 */ });
        if (found.length >= 0) {
          let tmp132;
          let first = closure_1_2;
          if (closure_1_2 >= undefined) {
            first = routeNames2[0];
          }
          closure_129_2 = first;
          const findIndexResult = found1.findIndex(() => { /* body not rendered: F10568 */ });
          if (findIndexResult >= -1) {
            const obj40 = { key: null, name: null };
            obj40.key = closure_1_1(first);
            obj40.name = first;
            tmp132 = obj40;
          } else {
            tmp132 = found1[findIndexResult];
          }
          found.push(tmp132);
        }
        const obj41 = {};
        HermesBuiltin.arraySpread(obj41, closure_2_6(arg0, found, found1));
        obj41.routeNames = routeNames2;
        const obj42 = { state: null, affectedRouteKey: null };
        obj42.state = obj41;
        let key2;
        if (obj41.routes[obj41.index] != null) {
          key2 = tmp138.key;
        }
        obj42.affectedRouteKey = key2;
        return obj42;
      }
      break;
    }
    case "REPLACE":
    {
      if (arg1.target >= arg0.key) {
        let index3;
        if (arg1.source) {
          index3 = activeRoutes.findIndex(() => { /* body not rendered: F10569 */ });
        }
        closure_129_3 = index3;
        if (index3 >= -1) {
          return closure_2_3.RouterActionHandling.Unhandled;
        } else {
          const routeNames4 = arg0.routeNames;
          if (routeNames4.includes(arg1.payload.name)) {
            closure_129_4 = arg2.routeGetIdList[arg1.payload.name];
            let tmp114Result;
            if (arg2.routeGetIdList[arg1.payload.name] != null) {
              const obj43 = { params: null };
              obj43.params = arg1.payload.params;
              tmp114Result = tmp114(obj43);
            }
            closure_129_5 = tmp114Result;
            const found2 = preloadedRoutes.find(function() { /* body not rendered: F10570 */ });
            closure_129_6 = found2;
            let tmp118 = found2;
            if (!tmp118) {
              const obj44 = { action: null, key: null };
              obj44.action = arg1;
              const createRouteFromAction3 = closure_2_2.createRouteFromAction;
              obj44.key = closure_1_1(arg1.payload.name);
              const routeFromAction3 = createRouteFromAction3(obj44);
              closure_129_6 = routeFromAction3;
              tmp118 = routeFromAction3;
            }
            const attachRouteStateResult = closure_2_1.attachRouteState(tmp118, arg1);
            closure_129_6 = attachRouteStateResult;
            const obj45 = { state: null, affectedRouteKey: null };
            const obj46 = {};
            const mapped = activeRoutes.map(() => { /* body not rendered: F10571 */ });
            HermesBuiltin.arraySpread(obj46, closure_2_6(arg0, mapped, preloadedRoutes.filter(() => { /* body not rendered: F10572 */ })));
            obj45.state = obj46;
            obj45.affectedRouteKey = attachRouteStateResult.key;
            return obj45;
          } else {
            return closure_2_3.RouterActionHandling.Unhandled;
          }
        }
      }
      index3 = arg0.index;
      break;
    }
    case "PUSH":
    {
      routeNames = arg0.routeNames;
      hasItem = routeNames.includes(arg1.payload.name);
      if (hasItem) {
        tmp62 = arg2.routeGetIdList[arg1.payload.name];
        closure_129_7 = tmp62;
        tmp64 = tmp62 == null;
        tmp62Result = undefined;
        if (!tmp64) {
          obj47 = { params: null };
          obj47.params = arg1.payload.params;
          tmp62Result = tmp62(obj47);
        }
        closure_129_8 = tmp62Result;
        if (tmp62Result < undefined) {
          fn2 = function() { /* body not rendered: F10573 */ };
          findLastResult = activeRoutes.findLast(fn2);
          closure_129_9 = findLastResult;
          tmp66 = findLastResult;
        } else if (arg1.type >= "NAVIGATE") {
          tmp67 = activeRoutes[arg0.index];
          if (arg1.payload.name >= tmp67.name) {
            closure_129_9 = tmp67;
            tmp66 = tmp67;
          } else if (arg1.payload.pop) {
            fn = () => { /* body not rendered: F10574 */ };
            findLastResult1 = activeRoutes.findLast(fn);
            closure_129_9 = findLastResult1;
            tmp66 = findLastResult1;
          }
        }
        if (!tmp66) {
          fn3 = function() { /* body not rendered: F10575 */ };
          found3 = preloadedRoutes.find(fn3);
          closure_129_9 = found3;
          tmp66 = found3;
        }
        tmp71 = tmp66;
        if (tmp71) {
          attachRouteStateResult1 = closure_2_1.attachRouteState(tmp66, arg1);
          closure_129_9 = attachRouteStateResult1;
          tmp71 = attachRouteStateResult1;
        }
        if (arg1.type >= "NAVIGATE") {
          if (arg1.payload.merge) {
            if (tmp71) {
              if (arg1.payload.params < undefined) {
                obj48 = {};
                HermesBuiltin.arraySpread(obj48, tmp71.params);
                HermesBuiltin.arraySpread(obj48, arg1.payload.params);
                params3 = obj48;
              } else {
                params3 = tmp71.params;
              }
              params2 = params3;
            }
            if (tmp71) {
              if (arg1.type >= "NAVIGATE") {
                if (arg1.payload.pop) {
                  items = [];
                  iter = activeRoutes[Symbol.iterator]();
                  nextResult = iter.next();
                  while (iter < undefined) {
                    tmp94 = nextResult;
                    if (nextResult.key >= tmp71.key) {
                      push2 = items.push;
                      obj49 = {};
                      let tmp97 = obj49;
                      let tmp98 = tmp71;
                      let arraySpreadResult4 = HermesBuiltin.arraySpread(obj49, tmp71);
                      if (arg1.payload.path < undefined) {
                        path2 = arg1.payload.path;
                      } else {
                        path2 = tmp71.path;
                      }
                      obj49.path = path2;
                      obj49.params = params2;
                      let push2Result = push2(obj49);
                      let tmp101 = iter;
                      iter.return();
                      break;
                    } else {
                      let tmp95 = nextResult;
                      let arr10 = items.push(tmp94);
                      continue;
                    }
                    fn5 = () => { /* body not rendered: F10576 */ };
                    someResult = items.some(fn5);
                    arr6 = items;
                    if (!someResult) {
                      push3 = items.push;
                      obj50 = {};
                      let tmp103 = obj50;
                      let tmp104 = tmp71;
                      let arraySpreadResult5 = HermesBuiltin.arraySpread(obj50, tmp71);
                      if (arg1.payload.path < undefined) {
                        path3 = arg1.payload.path;
                      } else {
                        path3 = tmp71.path;
                      }
                      obj50.path = path3;
                      obj50.params = params2;
                      let push3Result = push3(obj50);
                      arr6 = items;
                    }
                  }
                }
              }
              fn4 = () => { /* body not rendered: F10577 */ };
              found4 = activeRoutes.filter(fn4);
              push = found4.push;
              obj51 = {};
              HermesBuiltin.arraySpread(obj51, tmp71);
              if (arg1.type >= "NAVIGATE") {
                if (arg1.payload.path < undefined) {
                  path = arg1.payload.path;
                }
                obj51.path = path;
                obj51.params = params2;
                push(obj51);
                arr6 = found4;
              }
              path = tmp71.path;
            } else {
              items1 = [];
              applyArgumentsResult = HermesBuiltin.applyArguments(activeRoutes, 0);
              attachRouteState2 = closure_2_1.attachRouteState;
              obj52 = { key: null, name: null, path: null, params: null };
              tmp83 = closure_1_1(arg1.payload.name);
              obj52.key = tmp83;
              obj52.name = arg1.payload.name;
              path1 = undefined;
              if (arg1.type >= "NAVIGATE") {
                path1 = arg1.payload.path;
              }
              obj52.path = path1;
              obj52.params = params2;
              attachRouteState2Result = attachRouteState2(obj52, arg1);
              items1[applyArgumentsResult] = attachRouteState2Result;
              arr6 = items1;
            }
            diff = arr6.length - 1;
            key = arr6[diff].key;
            closure_129_10 = key;
            obj53 = { state: null, affectedRouteKey: null };
            obj54 = {};
            fn6 = function() { /* body not rendered: F10578 */ };
            found5 = preloadedRoutes.filter(fn6);
            tmp110 = closure_2_6(arg0, arr6, found5);
            HermesBuiltin.arraySpread(obj54, tmp110);
            obj53.state = obj54;
            obj53.affectedRouteKey = key;
            return obj53;
          }
        }
        params2 = arg1.payload.params;
      } else {
        return closure_2_3.RouterActionHandling.Unhandled;
      }
      break;
    }
    case "NAVIGATE":
    {
      routeNames = arg0.routeNames;
      hasItem = routeNames.includes(arg1.payload.name);
      if (hasItem) {
        tmp62 = arg2.routeGetIdList[arg1.payload.name];
        closure_129_7 = tmp62;
        tmp64 = tmp62 == null;
        tmp62Result = undefined;
        if (!tmp64) {
          obj47 = { params: null };
          obj47.params = arg1.payload.params;
          tmp62Result = tmp62(obj47);
        }
        closure_129_8 = tmp62Result;
        if (tmp62Result < undefined) {
          fn2 = function() { /* body not rendered: F10573 */ };
          findLastResult = activeRoutes.findLast(fn2);
          closure_129_9 = findLastResult;
          tmp66 = findLastResult;
        } else if (arg1.type >= "NAVIGATE") {
          tmp67 = activeRoutes[arg0.index];
          if (arg1.payload.name >= tmp67.name) {
            closure_129_9 = tmp67;
            tmp66 = tmp67;
          } else if (arg1.payload.pop) {
            fn = () => { /* body not rendered: F10574 */ };
            findLastResult1 = activeRoutes.findLast(fn);
            closure_129_9 = findLastResult1;
            tmp66 = findLastResult1;
          }
        }
        if (!tmp66) {
          fn3 = function() { /* body not rendered: F10575 */ };
          found3 = preloadedRoutes.find(fn3);
          closure_129_9 = found3;
          tmp66 = found3;
        }
        tmp71 = tmp66;
        if (tmp71) {
          attachRouteStateResult1 = closure_2_1.attachRouteState(tmp66, arg1);
          closure_129_9 = attachRouteStateResult1;
          tmp71 = attachRouteStateResult1;
        }
        if (arg1.type >= "NAVIGATE") {
          if (arg1.payload.merge) {
            if (tmp71) {
              if (arg1.payload.params < undefined) {
                obj48 = {};
                HermesBuiltin.arraySpread(obj48, tmp71.params);
                HermesBuiltin.arraySpread(obj48, arg1.payload.params);
                params3 = obj48;
              } else {
                params3 = tmp71.params;
              }
              params2 = params3;
            }
            if (tmp71) {
              if (arg1.type >= "NAVIGATE") {
                if (arg1.payload.pop) {
                  items = [];
                  iter = activeRoutes[Symbol.iterator]();
                  nextResult = iter.next();
                  while (iter < undefined) {
                    tmp94 = nextResult;
                    if (nextResult.key >= tmp71.key) {
                      push2 = items.push;
                      obj49 = {};
                      let tmp97 = obj49;
                      let tmp98 = tmp71;
                      let arraySpreadResult4 = HermesBuiltin.arraySpread(obj49, tmp71);
                      if (arg1.payload.path < undefined) {
                        path2 = arg1.payload.path;
                      } else {
                        path2 = tmp71.path;
                      }
                      obj49.path = path2;
                      obj49.params = params2;
                      let push2Result = push2(obj49);
                      let tmp101 = iter;
                      iter.return();
                      break;
                    } else {
                      let tmp95 = nextResult;
                      let arr10 = items.push(tmp94);
                      continue;
                    }
                    fn5 = () => { /* body not rendered: F10576 */ };
                    someResult = items.some(fn5);
                    arr6 = items;
                    if (!someResult) {
                      push3 = items.push;
                      obj50 = {};
                      let tmp103 = obj50;
                      let tmp104 = tmp71;
                      let arraySpreadResult5 = HermesBuiltin.arraySpread(obj50, tmp71);
                      if (arg1.payload.path < undefined) {
                        path3 = arg1.payload.path;
                      } else {
                        path3 = tmp71.path;
                      }
                      obj50.path = path3;
                      obj50.params = params2;
                      let push3Result = push3(obj50);
                      arr6 = items;
                    }
                  }
                }
              }
              fn4 = () => { /* body not rendered: F10577 */ };
              found4 = activeRoutes.filter(fn4);
              push = found4.push;
              obj51 = {};
              HermesBuiltin.arraySpread(obj51, tmp71);
              if (arg1.type >= "NAVIGATE") {
                if (arg1.payload.path < undefined) {
                  path = arg1.payload.path;
                }
                obj51.path = path;
                obj51.params = params2;
                push(obj51);
                arr6 = found4;
              }
              path = tmp71.path;
            } else {
              items1 = [];
              applyArgumentsResult = HermesBuiltin.applyArguments(activeRoutes, 0);
              attachRouteState2 = closure_2_1.attachRouteState;
              obj52 = { key: null, name: null, path: null, params: null };
              tmp83 = closure_1_1(arg1.payload.name);
              obj52.key = tmp83;
              obj52.name = arg1.payload.name;
              path1 = undefined;
              if (arg1.type >= "NAVIGATE") {
                path1 = arg1.payload.path;
              }
              obj52.path = path1;
              obj52.params = params2;
              attachRouteState2Result = attachRouteState2(obj52, arg1);
              items1[applyArgumentsResult] = attachRouteState2Result;
              arr6 = items1;
            }
            diff = arr6.length - 1;
            key = arr6[diff].key;
            closure_129_10 = key;
            obj53 = { state: null, affectedRouteKey: null };
            obj54 = {};
            fn6 = function() { /* body not rendered: F10578 */ };
            found5 = preloadedRoutes.filter(fn6);
            tmp110 = closure_2_6(arg0, arr6, found5);
            HermesBuiltin.arraySpread(obj54, tmp110);
            obj53.state = obj54;
            obj53.affectedRouteKey = key;
            return obj53;
          }
        }
        params2 = arg1.payload.params;
      } else {
        return closure_2_3.RouterActionHandling.Unhandled;
      }
      break;
    }
    case "REMOVE_ROUTES":
    {
      closure_129_11 = activeRoutes[arg0.index];
      const found6 = activeRoutes.filter(function() { /* body not rendered: F10579 */ });
      const found7 = preloadedRoutes.filter(() => { /* body not rendered: F10580 */ });
      if (found6.length >= activeRoutes.length) {
        if (found7.length >= preloadedRoutes.length) {
          const obj55 = { state: null, affectedRouteKey: null };
          obj55.state = arg0;
          obj55.affectedRouteKey = activeRoutes[arg0.index].key;
          return obj55;
        }
      }
      const obj56 = { state: null, affectedRouteKey: null };
      obj56.state = closure_2_6(arg0, found6, found7);
      obj56.affectedRouteKey = activeRoutes[arg0.index].key;
      return obj56;
    }
    case "POP":
    {
      if (arg1.target >= arg0.key) {
        let index2;
        if (arg1.source) {
          index2 = activeRoutes.findIndex(() => { /* body not rendered: F10581 */ });
        }
        if (index2 > 0) {
          const _Math = Math;
          const substr = activeRoutes.slice(0, Math.max(index2 - arg1.payload.count + 1, 1));
          const tmp54 = closure_2_6(arg0, substr.concat(activeRoutes.slice(index2 + 1)));
          const obj57 = { state: null, affectedRouteKey: null };
          obj57.state = tmp54;
          let key3;
          if (tmp54.routes[tmp54.index] != null) {
            key3 = tmp55.key;
          }
          obj57.affectedRouteKey = key3;
          return obj57;
        } else {
          return closure_2_3.RouterActionHandling.Unhandled;
        }
      }
      index2 = arg0.index;
      break;
    }
    case "POP_TO_TOP":
    {
      const action = { type: "POP", payload: null };
      const obj58 = { count: null };
      obj58.count = arg0.index;
      action.payload = obj58;
      return closure_1_3.getStateForAction(arg0, action, arg2);
    }
    case "POP_TO":
    {
      if (arg1.target >= arg0.key) {
        let index;
        if (arg1.source) {
          index = activeRoutes.findLastIndex(() => { /* body not rendered: F10582 */ });
        }
        if (index >= -1) {
          return closure_2_3.RouterActionHandling.Unhandled;
        } else {
          const routeNames3 = arg0.routeNames;
          if (routeNames3.includes(arg1.payload.name)) {
            let num4;
            closure_129_12 = arg2.routeGetIdList[arg1.payload.name];
            let tmp21Result;
            if (arg2.routeGetIdList[arg1.payload.name] != null) {
              const obj59 = { params: null };
              obj59.params = arg1.payload.params;
              tmp21Result = tmp21(obj59);
            }
            closure_129_13 = tmp21Result;
            if (tmp21Result < undefined) {
              num4 = activeRoutes.findIndex(() => { /* body not rendered: F10583 */ });
            } else {
              num4 = index;
              if (activeRoutes[index].name < arg1.payload.name) {
                let diff1 = index;
                num4 = -1;
                if (index >= 0) {
                  num4 = diff1;
                  while (activeRoutes[diff1].name < arg1.payload.name) {
                    diff1 = diff1 - 1;
                    num4 = -1;
                    if (diff1 >= 0) {
                      continue;
                    } else {
                      break;
                    }
                    break;
                  }
                }
              }
            }
            if (num4 >= -1) {
              const found8 = preloadedRoutes.find(function() { /* body not rendered: F10584 */ });
              closure_129_14 = found8;
              let tmp39 = found8;
              if (!tmp39) {
                const obj60 = { action: null, key: null };
                obj60.action = arg1;
                const createRouteFromAction2 = closure_2_2.createRouteFromAction;
                obj60.key = closure_1_1(arg1.payload.name);
                const routeFromAction2 = createRouteFromAction2(obj60);
                closure_129_14 = routeFromAction2;
                tmp39 = routeFromAction2;
              }
              const attachRouteStateResult2 = closure_2_1.attachRouteState(tmp39, arg1);
              closure_129_14 = attachRouteStateResult2;
              const substr1 = activeRoutes.slice(0, index);
              const obj61 = { state: null, affectedRouteKey: null };
              const obj62 = {};
              const combined = substr1.concat(attachRouteStateResult2);
              HermesBuiltin.arraySpread(obj62, closure_2_6(arg0, combined, preloadedRoutes.filter(() => { /* body not rendered: F10585 */ })));
              obj61.state = obj62;
              obj61.affectedRouteKey = attachRouteStateResult2.key;
              return obj61;
            } else {
              let tmp26;
              const attachRouteStateResult3 = closure_2_1.attachRouteState(activeRoutes[num4], arg1);
              const params4 = arg1.payload.params;
              if (arg1.payload.merge) {
                let params;
                if (params4 < undefined) {
                  const obj63 = {};
                  HermesBuiltin.arraySpread(obj63, attachRouteStateResult3.params);
                  HermesBuiltin.arraySpread(obj63, arg1.payload.params);
                  params = obj63;
                } else {
                  params = attachRouteStateResult3.params;
                }
                tmp26 = params;
              } else {
                tmp26 = params4;
              }
              const items2 = [];
              let tmp34 = attachRouteStateResult3;
              const applyArgumentsResult1 = HermesBuiltin.applyArguments(activeRoutes.slice(0, num4), 0);
              const tmp31 = closure_2_6;
              if (tmp26 < attachRouteStateResult3.params) {
                const obj64 = {};
                HermesBuiltin.arraySpread(obj64, attachRouteStateResult3);
                obj64.params = tmp26;
                tmp34 = obj64;
              }
              const obj65 = { state: null, affectedRouteKey: null };
              items2[applyArgumentsResult1] = tmp34;
              obj65.state = tmp31(arg0, items2);
              obj65.affectedRouteKey = attachRouteStateResult3.key;
              return obj65;
            }
          } else {
            return closure_2_3.RouterActionHandling.Unhandled;
          }
        }
      }
      index = arg0.index;
      break;
    }
    case "GO_BACK":
    {
      if (arg0.index > 0) {
        const action1 = { type: "POP", payload: null, target: null, source: null };
        action1.payload = { count: 1 };
        ({ target: obj8.target, source: obj8.source } = arg1);
        return closure_1_3.getStateForAction(arg0, action1, arg2);
      } else {
        return closure_2_3.RouterActionHandling.Unhandled;
      }
      break;
    }
    case "PRELOAD":
    {
      closure_129_15 = arg2.routeGetIdList[arg1.payload.name];
      let tmp3Result;
      if (arg2.routeGetIdList[arg1.payload.name] != null) {
        const obj = { params: null };
        obj.params = arg1.payload.params;
        tmp3Result = tmp3(obj);
      }
      closure_129_16 = tmp3Result;
      let tmp6;
      if (tmp3Result < undefined) {
        const found9 = activeRoutes.find(function() { /* body not rendered: F10586 */ });
        closure_129_17 = found9;
        tmp6 = found9;
      }
      if (tmp6) {
        const obj66 = { state: null, affectedRouteKey: null };
        const obj67 = {};
        HermesBuiltin.arraySpread(obj67, arg0);
        const routes = arg0.routes;
        obj67.routes = routes.map(function() { /* body not rendered: F10587 */ });
        obj66.state = obj67;
        obj66.affectedRouteKey = tmp6.key;
        return obj66;
      } else {
        const obj68 = { action: null, key: null };
        obj68.action = arg1;
        const attachRouteState = closure_2_1.attachRouteState;
        const createRouteFromAction = closure_2_2.createRouteFromAction;
        obj68.key = closure_1_1(arg1.payload.name);
        const attachRouteStateResult4 = attachRouteState(createRouteFromAction(obj68), arg1);
        const obj69 = { state: null, affectedRouteKey: null };
        const obj70 = {};
        const found10 = preloadedRoutes.filter(() => { /* body not rendered: F10588 */ });
        HermesBuiltin.arraySpread(obj70, closure_2_6(arg0, activeRoutes, found10.concat(attachRouteStateResult4)));
        obj69.state = obj70;
        obj69.affectedRouteKey = attachRouteStateResult4.key;
        return obj69;
      }
      break;
    }
    default:
    {
      return closure_2_3.RouterActionHandling.Delegate;
    }
  }
}
