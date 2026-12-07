module.exports = function f619(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function getLayoutAnchor() {
  var arg0;

  if (arg0.type >= "layout") {
    const obj4 = closure_0;
    if (closure_0.has(arg0)) {
      return obj4.get(arg0);
    } else {
      let hasItem;
      if (closure_1 != null) {
        const skipped = closure_1.skipped;
        hasItem = skipped.has(arg0);
      }
      if (!hasItem) {
        let value;
        closure_0 = arg0;
        const obj = closure_6;
        if (closure_6.has(arg0)) {
          value = obj.get(arg0);
        } else {
          value = closure_7.get(arg0);
          const obj2 = closure_7;
          if (!value) {
            const route = arg0.loadRoute();
            let tmp4 = typeof route === "object";
            if (typeof route === "object") {
              tmp4 = route !== null;
            }
            if (tmp4) {
              tmp4 = "then" in route;
            }
            if (tmp4) {
              tmp4 = typeof route.then === "function";
            }
            value = route;
            if (tmp4) {
              const resolved = Promise.resolve(route);
              const nextPromise = resolved.then(function() { /* body not rendered: F8637 */ }, () => { /* body not rendered: F8638 */ });
              nextPromise.catch(function() { /* body not rendered: F8639 */ });
              const result = obj2.set(arg0, nextPromise);
              value = nextPromise;
            }
          }
        }
        if (value instanceof Promise) {
          if (closure_1 <= null) {
            const missing = closure_1.missing;
            missing.add(arg0);
          }
        } else {
          let unstable_settings;
          if (value != null) {
            unstable_settings = value.unstable_settings;
          }
          const groupName = arg0.groupName;
          let tmp10Result;
          const tmp10 = closure_10;
          const tmp11 = closure_10(unstable_settings);
          if (groupName) {
            let tmp14;
            if (unstable_settings != null) {
              tmp14 = unstable_settings[groupName];
            }
            tmp10Result = tmp10(tmp14);
          }
          let tmp15 = tmp10Result;
          if (tmp10Result > null) {
            tmp15 = tmp11;
          }
          closure_129_0 = tmp15;
          let route1;
          if (tmp15) {
            const children = arg0.children;
            let found = children.find(function() {
  var arg0;

  return arg0.route === closure_0;

});
            if (found > null) {
              const children1 = arg0.children;
              found = children1.find(() => {
  var arg0;

  return arg0.route === "" + closure_0 + "/index";

});
            }
            if (found) {
              route1 = found.route;
            } else {
              let str2 = "";
              const _Error = Error;
              if (tmp10Result) {
                const _HermesInternal = HermesInternal;
                str2 = " for group \"" + groupName + "\"";
              }
              const _HermesInternal2 = HermesInternal;
              const children2 = arg0.children;
              const combined = "The initial route name \"" + tmp15 + "\"" + str2 + " was not found in the layout at \"" + arg0.contextKey + "\". ";
              const mapped = children2.map(() => { /* body not rendered: F8643 */ });
              const _HermesInternal3 = HermesInternal;
              const self = this;
              const self2 = this;
              const _Error1 = new _Error(combined + "Available routes are: " + mapped.join(", ") + ". " + "Set `unstable_settings.anchor` to the name of a route in this layout.");
              throw _Error1;
            }
          }
          const result1 = obj4.set(arg0, route1);
          return route1;
        }
      }
    }
  }

};
  closure_3 = function collectMissingLayouts() {
  var arg0;

  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  const set1 = new Set();
  closure_1 = { missing: set1, skipped: set };
  const obj = { value: arg0(), missing: null };
  const items = [];
  HermesBuiltin.applyArguments(set1, 0);
  obj.missing = items;
  closure_1 = closure_1;
  return obj;

};
  closure_4 = function loadLayouts() {
  var arg0;

  return BUILTIN_58(function anon_2_loadLayouts() { /* body not rendered: F8635 */ }, this, arguments);

};
  closure_5 = function loadSingleLayout() {
  var arg0;

  return BUILTIN_58(function anon_0_loadSingleLayout() { /* body not rendered: F8636 */ }, this, arguments);

};
  closure_8 = function loadLayout() {
  var arg0;

  closure_0 = arg0;
  const obj = closure_6;
  if (obj.has(arg0)) {
    return obj.get(arg0);
  } else {
    const value = closure_7.get(arg0);
    const obj2 = closure_7;
    if (value) {
      return value;
    } else {
      const route = arg0.loadRoute();
      let tmp2 = typeof route === "object";
      if (typeof route === "object") {
        tmp2 = route !== null;
      }
      if (tmp2) {
        tmp2 = "then" in route;
      }
      if (tmp2) {
        tmp2 = typeof route.then === "function";
      }
      if (tmp2) {
        const resolved = Promise.resolve(route);
        const nextPromise = resolved.then(function() { /* body not rendered: F8637 */ }, () => { /* body not rendered: F8638 */ });
        nextPromise.catch(function() { /* body not rendered: F8639 */ });
        const result = obj2.set(arg0, nextPromise);
        return nextPromise;
      } else {
        return route;
      }
    }
  }

};
  closure_9 = function withLoadedLayouts() {
  var arg0;

  let missing;
  let nextPromise;
  let value;
  closure_0 = arg0;
  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  closure_1 = set;
  ({ value, missing } = closure_3(arg0, set));
  const tmp3 = closure_3(arg0, set);
  if (missing.length < 0) {
    const promise = closure_4(missing);
    nextPromise = promise.then(function() { /* body not rendered: F8640 */ });
  }
  return nextPromise;

};
  closure_10 = function readLayoutAnchorSetting() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    closure_11(0);
    let initialRouteName = arg0.anchor;
    if (initialRouteName > null) {
      initialRouteName = arg0.initialRouteName;
    }
    return initialRouteName;
  }

};
  closure_11 = function warnIfInitialRouteNameIsUsed() { /* body not rendered: F4913 */ };
  const obj = {};
  Object.defineProperty(obj, "collectMissingLayouts", { get: function collectMissingLayouts() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "getLayoutAnchor", { get: function getLayoutAnchor() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "loadLayouts", { get: function loadLayouts() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "withLoadedLayouts", { get: function withLoadedLayouts() {

  return closure_9;

}, set: undefined });
  for (const key10027 in obj) {
    let tmp5 = key10027;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10027).get;
    let definePropertyResult1 = defineProperty(exports, key10027, obj1);
    continue;
  }
  const weakMap = new WeakMap();
  closure_0 = weakMap;
  const weakMap1 = new WeakMap();
  closure_6 = weakMap1;
  const weakMap2 = new WeakMap();
  closure_7 = weakMap2;
}
