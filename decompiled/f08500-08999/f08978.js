function f8978(arg0) {
  if (arg0.startsWith("/")) {
    const tmp6 = closure_1_0;
    let config1;
    const tmp5 = closure_1_1;
    if (closure_1_0 != null) {
      config1 = tmp6.config;
    }
    const tmp5Result = tmp5(arg0, config1);
    if (tmp5Result) {
      let substr;
      let config2;
      if (tmp6 != null) {
        config2 = tmp6.config;
      }
      if (config2) {
        const config = tmp6.config;
        if (typeof config === "object") {
          if (config < null) {
            const obj1 = { initialRouteName: null, screens: null };
            obj1.initialRouteName = config.initialRouteName;
            let fromEntriesResult;
            if (config.screens) {
              const _Object = Object;
              const _Object2 = Object;
              const entries = Object.entries(config.screens);
              fromEntriesResult = fromEntries(entries.map(() => { /* body not rendered: F8977 */ }));
            }
            obj1.screens = fromEntriesResult;
            let obj = obj1;
          }
        }
        obj = {};
      }
      if (tmp5Result.index <= null) {
        const routes = tmp5Result.routes;
        substr = routes.slice(0, tmp5Result.index + 1);
      } else {
        substr = tmp5Result.routes;
      }
      if (substr.length < 1) {
        if (substr.length >= 2) {
          let initialRouteName;
          const name = substr[0].name;
          if (tmp14 != null) {
            initialRouteName = tmp14.initialRouteName;
          }
        }
        const action = { type: "RESET", payload: null };
        const obj12 = {};
        HermesBuiltin.arraySpread(obj12, tmp5Result);
        obj12.__internal__routerActionState = true;
        action.payload = obj12;
        return action;
      }
      if (substr[substr.length - 1]) {
        let obj18;
        const obj13 = { name: null };
        obj13.name = substr[substr.length - 1].name;
        let tmp25;
        if (substr[substr.length - 1].params < undefined) {
          const obj14 = { params: null };
          obj14.params = substr[substr.length - 1].params;
          tmp25 = obj14;
        }
        HermesBuiltin.arraySpread(obj13, tmp25);
        let tmp29;
        if (substr[substr.length - 1].path < undefined) {
          const obj15 = { path: null };
          obj15.path = substr[substr.length - 1].path;
          tmp29 = obj15;
        }
        HermesBuiltin.arraySpread(obj13, tmp29);
        let tmp33;
        if (substr[substr.length - 1].state < undefined) {
          const obj16 = { state: null };
          const obj17 = {};
          HermesBuiltin.arraySpread(obj17, substr[substr.length - 1].state);
          obj17.__internal__routerActionState = true;
          obj16.state = obj17;
          tmp33 = obj16;
        }
        HermesBuiltin.arraySpread(obj13, tmp33);
        if (substr[substr.length - 1].state < undefined) {
          obj18 = { pop: true };
        } else {
          let config3;
          if (tmp6 != null) {
            config3 = tmp6.config;
          }
          let tmp41;
          if (config3 != null) {
            const screens = config3.screens;
            if (screens != null) {
              tmp41 = screens[tmp40];
            }
          }
          let tmp42 = typeof tmp41 === "object";
          if (typeof tmp41 === "object") {
            tmp42 = tmp41.screens !== undefined;
          }
          if (tmp42) {
            const _Object3 = Object;
            tmp42 = Object.keys(tmp41.screens).length > 0;
          }
        }
        const action1 = { type: "NAVIGATE", payload: null };
        HermesBuiltin.arraySpread(obj13, obj18);
        action1.payload = obj13;
        return action1;
      } else {
        const _Error3 = Error;
        const self5 = this;
        const self6 = this;
        const error = new Error("Failed to parse the href to a navigation state.");
        throw error;
      }
    } else {
      const _Error2 = Error;
      const self3 = this;
      const self4 = this;
      const error1 = new Error("Failed to parse the href to a navigation state.");
      throw error1;
    }
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error2 = new Error("The href must start with '/' (" + arg0 + ").");
    throw error2;
  }
}
