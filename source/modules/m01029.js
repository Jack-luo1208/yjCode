module.exports = function f1031(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expolinking() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_7(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_2 = function _expolinking() {

  return closure_0;

};
  return value;

};
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_7 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_8 = function applyRedirects() {
  var arg0, arg1;

  if (typeof arg0 === "string") {
    const tmp9 = arg1;
    if (tmp9) {
      closure_129_0 = closure_4.cleanPath(arg0);
      const found = arg1.find(() => {
  var arg0;

  let obj;
  [obj] = arg0;
  return obj.test(closure_0);

});
      if (found) {
        if (found[2]) {
          const destination = found[1].destination;
          let combined = destination;
          if (destination.startsWith("//")) {
            const _HermesInternal = HermesInternal;
            combined = "https:" + destination;
          }
          const obj = closure_2();
          obj.openURL(combined);
          return combined;
        } else {
          return closure_8(closure_10(arg0, found[1]), arg1);
        }
      } else {
        return arg0;
      }
    }
  }
  return arg0;

};
  closure_9 = function getRedirectModule() { /* body not rendered: F6842 */ };
  closure_10 = function convertRedirect() {
  var arg0, arg1;

  let tmp6;
  let tmp8;
  const obj = {};
  const searchResult = arg0.search(/[?#]/);
  let str = arg0;
  if (searchResult !== -1) {
    str = arg0.slice(0, searchResult);
  }
  let str2 = "";
  if (searchResult !== -1) {
    str2 = arg0.slice(searchResult);
  }
  const parts = str.split("/");
  const found = parts.filter(Boolean);
  const str3 = arg1.source;
  const parts1 = str3.split("/");
  const found1 = parts1.filter(Boolean);
  const entries = found1.entries();
  const iter = entries[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp18 = nextResult;
    [tmp6, tmp8] = nextResult;
    let tmp9 = closure_5;
    let tmp10 = tmp7;
    let matchDynamicNameResult = closure_5.matchDynamicName(tmp8);
    let tmp12 = matchDynamicNameResult;
    if (tmp12) {
      let tmp13 = matchDynamicNameResult;
      let tmp14 = matchDynamicNameResult;
      let name = tmp12.name;
      if (tmp12.deep) {
        obj[name] = found.slice(tmp5);
        let tmp16 = iter;
        iter.return();
        break;
      } else {
        let tmp15 = tmp5;
        obj[name] = found[tmp6];
        continue;
      }
      let tmp17 = closure_11;
      let _HermesInternal = HermesInternal;
      return "/" + closure_11(arg1.destination, obj) + str2;
    }
    continue;
  }

};
  closure_11 = function mergeVariablesWithPath() { /* body not rendered: F6844 */ };
  const obj = {};
  Object.defineProperty(obj, "applyRedirects", { get: function applyRedirects() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "convertRedirect", { get: function convertRedirect() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "getRedirectModule", { get: function getRedirectModule() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "mergeVariablesWithPath", { get: function mergeVariablesWithPath() {

  return closure_11;

}, set: undefined });
  for (const key10028 in obj) {
    let tmp2 = key10028;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10028).get;
    let definePropertyResult1 = defineProperty(exports, key10028, obj1);
    continue;
  }
  closure_4 = require(671);
  closure_5 = require(613);
  closure_6 = require(672);
}
