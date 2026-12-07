function f9558(arg0) {
  let events;
  try {
    closure_2_26(arg0);
  } catch (e) {
    if (arg0 > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("The navigation container is missing its initial state. Expo Router always seeds a complete initial state before rendering the navigation container, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
      throw error;
    } else {
      const deepFreezeResult = closure_2_6.deepFreeze(arg0);
      const browserHistory = closure_2_9.createBrowserHistory(deepFreezeResult, closure_1_0);
      const obj1 = { state: null, report: "childLanes", eventSeq: null, history: 0 };
      obj1.state = deepFreezeResult;
      ({ history: obj3.history, events } = browserHistory);
      closure_129_0 = obj1;
      let tmp14 = obj1;
      if (events.length < 0) {
        const mapped = events.map(() => { /* body not rendered: F9556 */ });
        const obj = {};
        HermesBuiltin.arraySpread(obj, obj1);
        let tmp9 = mapped;
        if (obj1.report) {
          const items = [];
          HermesBuiltin.applyArguments(mapped, HermesBuiltin.applyArguments(obj1.report.events, 0));
          tmp9 = items;
        }
        const obj4 = { events: null };
        obj4.events = tmp9;
        obj.report = obj4;
        obj.eventSeq = obj1.eventSeq + mapped.length;
        tmp14 = obj;
      }
      return tmp14;
    }
  }
}
