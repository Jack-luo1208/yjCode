module.exports = function f669(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function validatePathConfig() {
  var arg0;

  try {
  } catch (e) {
    closure_0 = arg0;
    let flag = arg1;
    if (arg1 >= undefined) {
      flag = true;
    }
    closure_1 = flag;
    closure_2 = undefined;
    let obj = null;
    if (!flag) {
      obj = { _route: "object", exact: "boolean", stringify: "object", parse: "object" };
    }
    const obj1 = { path: "string", initialRouteName: "string", screens: "object" };
    HermesBuiltin.arraySpread(obj1, obj);
    closure_2 = obj1;
    if (typeof arg0 === "object") {
      if (arg0 < null) {
        const _Object4 = Object;
        const _Object5 = Object;
        const keys = Object.keys(arg0);
        const found = keys.filter(() => { /* body not rendered: F8758 */ });
        const mapped = found.map(function() {
  var arg0;

  if (arg0 in closure_2) {
    const tmp = closure_2[arg0];
    const tmp3 = closure_0[arg0];
    if (tmp3 < undefined) {
      if (typeof tmp3 < tmp) {
        const items = [, ];
        items[0] = arg0;
        const _HermesInternal = HermesInternal;
        items[1] = "expected '" + tmp + "', got '" + typeof tmp3 + "'";
        return items;
      }
    }
    return null;
  } else {
    const items1 = [, ];
    items1[0] = arg0;
    items1[1] = "extraneous";
    return items1;
  }

});
        const _Boolean = Boolean;
        const fromEntriesResult = fromEntries(mapped.filter(Boolean));
        const _Object6 = Object;
        if (Object.keys(fromEntriesResult).length) {
          const _Error2 = Error;
          const tmp10 = closure_0;
          if (typeof closure_0 !== "function") {
            const merged = Object.assign();
          }
          const _Object2 = Object;
          const entries = Object.entries(fromEntriesResult);
          const mapped1 = entries.map(function() { /* body not rendered: F8761 */ });
          const joined = mapped1.join("\n");
          if (typeof tmp10 !== "function") {
            const merged1 = Object.assign();
          }
          const _Object3 = Object;
          const entries1 = Object.entries(obj1);
          const mapped2 = entries1.map(function() { /* body not rendered: F8761 */ });
          const _HermesInternal2 = HermesInternal;
          const self3 = this;
          const self4 = this;
          const _Error21 = new _Error2("Found invalid properties in the configuration:\n" + joined + "\n\nYou can only specify the following properties:\n" + mapped2.join("\n") + "\n\nIf you want to specify configuration for screens, you need to specify them under a 'screens' property.\n\nExpo Router generates its linking configuration from files in the app directory.");
          throw _Error21;
        } else {
          if (flag) {
            if ("path" in arg0) {
              if (typeof arg0.path === "string") {
                const path = arg0.path;
                if (path.includes(":")) {
                  const _Error = Error;
                  const _HermesInternal = HermesInternal;
                  const self = this;
                  const self2 = this;
                  const error = new Error("Found invalid path '" + arg0.path + "'. The 'path' in the top-level configuration cannot contain patterns for params.");
                  throw error;
                }
              }
            }
          }
          if ("screens" in arg0) {
            if (arg0.screens) {
              const _Object = Object;
              const entries2 = Object.entries(arg0.screens);
              const item = entries2.forEach(() => {
  var arg0;

  let tmp;
  [, tmp] = arg0;
  if (typeof tmp !== "string") {
    closure_2(tmp, false);
  }

});
            }
          }
        }
      }
    }
    const _Error3 = Error;
    const _JSON = JSON;
    const _HermesInternal3 = HermesInternal;
    const self5 = this;
    const self6 = this;
    const error1 = new Error("Expected the configuration to be an object, but got " + JSON.stringify(arg0) + ".");
    throw error1;
  }

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "validatePathConfig", obj);
  closure_0 = function formatToList() { /* body not rendered: F5186 */ };
  closure_1 = new Set(["preserveDynamicRoutes", "preserveGroups", "shouldEncodeURISegment"]);
  const set = new Set(["preserveDynamicRoutes", "preserveGroups", "shouldEncodeURISegment"]);
}
