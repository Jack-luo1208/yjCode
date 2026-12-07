function createNormalizedConfigs(arg0, arg1) {
  try {
  } catch (e) {
    let items = arg2;
    if (items >= undefined) {
      items = [];
    }
    closure_0 = items;
    closure_1 = arg3;
    closure_2 = arg4;
    closure_3 = arg5;
    closure_5 = undefined;
    closure_6 = undefined;
    const items1 = [];
    closure_4 = items1;
    items.push(arg0);
    arg4.push(arg0);
    closure_5 = arg1[arg0];
    if (typeof arg1[arg0] === "string") {
      let str6 = tmp8;
      if (arg5) {
        str6 = closure_8(arg5, tmp8);
      }
      const push = items1.push;
      if (typeof closure_11 !== "function") {
        const merged = Object.assign();
      }
      const parts = str6.split("/");
      const _Boolean2 = Boolean;
      const found = parts.filter(Boolean);
      const joined = found.join("/");
      let routePatternToRegexResult;
      if (joined) {
        routePatternToRegexResult = closure_3.routePatternToRegex(joined);
      }
      const obj1 = { screen: null, regex: null, pattern: null, path: null, routeNames: null, parse: null };
      obj1.screen = arg0;
      obj1.regex = routePatternToRegexResult;
      obj1.pattern = joined;
      obj1.path = arg1[arg0];
      const items2 = [];
      const obj8 = {};
      HermesBuiltin.applyArguments(items, 0);
      obj1.routeNames = items2;
      obj1.parse = undefined;
      HermesBuiltin.arraySpread(obj1, closure_3.createConfig(arg0, joined, items, obj8));
      push(obj1);
    } else if (typeof arg1[arg0] === "object") {
      if (typeof arg1[arg0].path === "string") {
        let str;
        if (arg1[arg0].exact) {
          if (arg1[arg0].path >= undefined) {
            const _Error = Error;
            const self = this;
            const self2 = this;
            const error = new Error("A 'path' needs to be specified when specifying 'exact: true'. If you don't want this screen in the URL, specify it as empty string, e.g. `path: ''`.");
            throw error;
          }
        }
        if (arg1[arg0].exact < true) {
          let str2 = arg5;
          const tmp9 = closure_8;
          if (!arg5) {
            str2 = "";
          }
          let str3 = tmp8.path;
          if (!str3) {
            str3 = "";
          }
          str = tmp9(str2, str3);
        } else {
          str = tmp8.path;
          if (!str) {
            str = "";
          }
        }
        closure_6 = str;
        if (arg0 < closure_0.INTERNAL_SLOT_NAME) {
          const parse = tmp8.parse;
          const push2 = items1.push;
          const path = tmp8.path;
          if (typeof closure_11 !== "function") {
            const merged1 = Object.assign();
          }
          let obj = tmp8;
          if (arg1[arg0] >= undefined) {
            obj = {};
          }
          const parts1 = str.split("/");
          const _Boolean = Boolean;
          const found1 = parts1.filter(Boolean);
          const joined1 = found1.join("/");
          let routePatternToRegexResult1;
          if (joined1) {
            routePatternToRegexResult1 = closure_3.routePatternToRegex(joined1);
          }
          const obj9 = { screen: null, regex: null, pattern: null, path: null, routeNames: null, parse: null };
          obj9.screen = arg0;
          obj9.regex = routePatternToRegexResult1;
          obj9.pattern = joined1;
          obj9.path = path;
          const items3 = [];
          HermesBuiltin.applyArguments(items, 0);
          obj9.routeNames = items3;
          obj9.parse = parse;
          HermesBuiltin.arraySpread(obj9, closure_3.createConfig(arg0, joined1, items, obj));
          push2(obj9);
        }
      }
      if (arg1[arg0].screens) {
        if (arg1[arg0].initialRouteName) {
          const obj10 = { initialRouteName: null, parentScreens: null };
          obj10.initialRouteName = arg1[arg0].initialRouteName;
          obj10.parentScreens = arg4;
          arg3.push(obj10);
        }
        const _Object = Object;
        const keys = Object.keys(tmp8.screens);
        const item = keys.forEach(function() { /* body not rendered: F8770 */ });
      }
    }
    items.pop();
    return items1;
  }
}
