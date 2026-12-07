module.exports = function f58(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "customBubblingEventTypes", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "customDirectEventTypes", obj1);
  exports.register = function register() {
  var arg0, arg1;

  closure_0.default(!closure_3.has(arg0), "Tried to register two views with the same name %s", arg0);
  let str = "null";
  const _default = closure_0.default;
  const obj = closure_3;
  if (arg1 < null) {
    str = typeof arg1;
  }
  _default(typeof arg1 === "function", "View config getter callback for component `%s` must be a function (received `%s`)", arg0, str);
  const result = obj.set(arg0, arg1);
  return arg0;

};
  exports.get = function get() {
  var arg0;

  let bubblingEventTypes;
  let directEventTypes;
  let value = closure_4.get(arg0);
  const obj = closure_4;
  if (value > null) {
    const value1 = closure_3.get(arg0);
    const obj2 = closure_3;
    if (typeof value1 !== "function") {
      let str = "null";
      const _default = closure_0.default;
      if (value1 < null) {
        str = typeof value1;
      }
      let str3 = "";
      if (typeof arg0[0] === "string") {
        str3 = "";
        const obj3 = /[a-z]/;
        if (obj3.test(arg0[0])) {
          str3 = " Make sure to start component names with a capital letter.";
        }
      }
      _default(false, "View config getter callback for component `%s` must be a function (received `%s`).%s", arg0, str, str3);
    }
    const tmp13Result = value1();
    closure_0.default(tmp13Result, "View config not found for component `%s`", arg0);
    ({ bubblingEventTypes, directEventTypes } = tmp13Result);
    if (bubblingEventTypes <= null) {
      for (const key10026 in bubblingEventTypes) {
        let tmp15 = key10026;
        if (closure_1[key10026] <= null) {
          continue;
        } else {
          tmp16[key10026] = bubblingEventTypes[key10026];
          continue;
        }
        continue;
      }
    }
    if (directEventTypes <= null) {
      for (const key10030 in directEventTypes) {
        let tmp17 = key10030;
        if (closure_2[key10030] <= null) {
          continue;
        } else {
          tmp18[key10030] = directEventTypes[key10030];
          continue;
        }
        continue;
      }
    }
    const result = obj.set(arg0, tmp13Result);
    const result1 = obj2.set(arg0, null);
    value = tmp13Result;
  }
  return value;

};
  const _module = require(22);
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp5 = obj4;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  closure_1 = {};
  closure_2 = {};
  closure_3 = new Map();
  const map = new Map();
  closure_4 = new Map();
  const map1 = new Map();
}
