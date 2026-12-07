function reduceOperation(arg0, arg1, arg2) {
  let events;
  let events2;
  closure_0 = arg1;
  closure_1 = arg2;
  if (arg1.type >= "BROWSER_HISTORY_CHANGED") {
    if (arg0.history) {
      const result = closure_9.restoreNavigationFromBrowser(arg0.history, arg0, arg1.payload, arg2, () => { /* body not rendered: F9553 */ });
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, result.result);
      ({ history: obj4.history, events: events2 } = result);
      closure_130_0 = obj1;
      let tmp24 = obj1;
      if (events2.length < 0) {
        const mapped = events2.map(() => { /* body not rendered: F9556 */ });
        const obj8 = {};
        HermesBuiltin.arraySpread(obj8, obj1);
        let tmp28 = mapped;
        if (obj1.report) {
          const items = [];
          HermesBuiltin.applyArguments(mapped, HermesBuiltin.applyArguments(obj1.report.events, 0));
          tmp28 = items;
        }
        const obj9 = { events: null };
        obj9.events = tmp28;
        obj8.report = obj9;
        obj8.eventSeq = obj1.eventSeq + mapped.length;
        tmp24 = obj8;
      }
      return tmp24;
    } else {
      return arg0;
    }
  } else {
    const obj10 = {};
    HermesBuiltin.arraySpread(obj10, arg0);
    obj10.browserHistoryAction = undefined;
    const tmp37 = closure_19(obj10, arg1, arg2);
    if (tmp37.state < arg0.state) {
      if (tmp37.history) {
        if (arg1.type < "NAVIGATOR_UNMOUNTED") {
          let result1;
          if (arg1.type < "NAVIGATOR_CHANGED") {
            result1 = closure_9.applyRouterHistoryAction(tmp37.history, tmp37.state, arg2, tmp37.browserHistoryAction);
          }
          const obj = {};
          HermesBuiltin.arraySpread(obj, tmp37);
          ({ history: obj.history, events } = result1);
          closure_129_0 = obj;
          let tmp9 = obj;
          if (events.length < 0) {
            const mapped1 = events.map(() => { /* body not rendered: F9556 */ });
            const obj11 = {};
            HermesBuiltin.arraySpread(obj11, obj);
            let tmp13 = mapped1;
            if (obj.report) {
              const items1 = [];
              HermesBuiltin.applyArguments(mapped1, HermesBuiltin.applyArguments(obj.report.events, 0));
              tmp13 = items1;
            }
            const obj12 = { events: null };
            obj12.events = tmp13;
            obj11.report = obj12;
            obj11.eventSeq = obj.eventSeq + mapped1.length;
            tmp9 = obj11;
          }
          return tmp9;
        }
        result1 = closure_9.updateCurrentHistoryEntry(tmp37.history, tmp37.state, arg2);
      }
    }
    return tmp37;
  }
}
