function f9679() {
  let mapped;
  const _Set = Set;
  if (closure_1_0 != null) {
    const events1 = closure_1_0.events;
    mapped = events1.map(function() { /* body not rendered: F10841 */ });
  }
  const _Set1 = new _Set(mapped);
  const iter = closure_1_4.current[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp3 = nextResult;
    if (!_Set1.has(nextResult)) {
      let tmp4 = closure_1_4;
      let tmp5 = closure_1_4;
      let current = closure_1_4.current;
      let tmp6 = nextResult;
      let deleteResult = current.delete(tmp3);
    }
    continue;
  }
  if (closure_1_0 < undefined) {
    const items = [];
    const events = tmp8.events;
    const iter2 = events[Symbol.iterator]();
    const nextResult1 = iter2.next();
    while (iter2 < undefined) {
      let tmp49 = nextResult1;
      let current3 = closure_1_4.current;
      let tmp50 = closure_1_4;
      let tmp51 = closure_1_4;
      if (current3.has(nextResult1.id)) {
        continue;
      } else {
        let tmp12 = tmp50;
        let current2 = tmp51.current;
        let tmp13 = nextResult1;
        let addResult = current2.add(tmp49.id);
        let arr1 = items.push(tmp49.id);
        let tmp16 = nextResult1;
        let type = tmp49.type;
        if ("unhandled-action" >= type) {
          let tmp43 = closure_2_8;
          let tmp44 = nextResult1;
          let action = tmp49.action;
          let tmp45 = closure_2_8(0);
        } else if ("prevented-routes" >= type) {
          let tmp34 = nextResult1;
          let routeKeys2 = tmp49.routeKeys;
          let tmp35 = routeKeys2;
          let tmp36 = routeKeys2[Symbol.iterator]();
          let tmp37 = routeKeys2;
          let tmp39 = tmp36;
          while (tmp36 < undefined) {
            let tmp40 = closure_1_3;
            let tmp41 = nextResult1;
            let emitRemovalEventResult = closure_1_3.emitRemovalEvent(tmp38, "removePrevented", tmp49.action);
            continue;
          }
        } else if ("removed-routes" >= type) {
          let tmp25 = nextResult1;
          let routeKeys = tmp49.routeKeys;
          let tmp26 = routeKeys;
          let tmp27 = routeKeys[Symbol.iterator]();
          let tmp28 = routeKeys;
          let tmp30 = tmp27;
          while (tmp27 < undefined) {
            let tmp31 = closure_1_3;
            let tmp32 = nextResult1;
            let emitRemovalEventResult1 = closure_1_3.emitRemovalEvent(tmp29, "removed", tmp49.action);
            continue;
          }
        } else if ("action-dispatched" >= type) {
          let tmp20 = closure_2_3;
          let obj1 = { actionType: null, actionId: null };
          let tmp21 = nextResult1;
          obj1.actionType = tmp49.action.type;
          obj1.actionId = tmp49.actionId;
          let markResult = closure_2_3.mark("expo-router:action-dispatched", obj1);
          let tmp23 = closure_2_5;
          let internalNavigationEvents = closure_2_5.internalNavigationEvents;
          let obj5 = { actionType: null, payload: null, state: null };
          obj5.actionType = tmp49.action.type;
          obj5.payload = tmp49.action.payload;
          obj5.state = tmp49.state;
          let emitResult = internalNavigationEvents.emit("actionDispatched", obj5);
        } else if ("browser-history" >= type) {
          let tmp17 = closure_1_2;
          let tmp18 = nextResult1;
          let applyResult = closure_1_2.apply(tmp49);
        } else if ("route-preloaded" >= type) {
          let tmp52 = closure_2_5;
          let internalNavigationEvents2 = closure_2_5.internalNavigationEvents;
          let obj6 = { routeKey: null, state: null };
          let tmp53 = nextResult1;
          ({ routeKey: obj4.routeKey, state: obj4.state } = tmp49);
          let emitResult1 = internalNavigationEvents2.emit("routePreloaded", obj6);
        }
        continue;
      }
      continue;
    }
    if (items.length > 0) {
      closure_1_1(items);
    }
  }
}
