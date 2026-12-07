function f666(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let value;
  closure_4 = function _getRequireWildcardCache() { /* body not rendered: F5159 */ };
  closure_7 = function getPathFromState() { /* body not rendered: F5160 */ };
  closure_8 = function getPathDataFromState() { /* body not rendered: F5161 */ };
  closure_12 = function appendBaseUrl() { /* body not rendered: F5162 */ };
  const obj = {};
  Object.defineProperty(obj, "appendBaseUrl", { get: function appendBaseUrl() { /* body not rendered: F5163 */ }, set: undefined });
  Object.defineProperty(obj, "getPathDataFromState", { get: function getPathDataFromState() { /* body not rendered: F5164 */ }, set: undefined });
  Object.defineProperty(obj, "getPathFromState", { get: function getPathFromState() { /* body not rendered: F5165 */ }, set: undefined });
  for (const key10021 in obj) {
    let tmp13 = key10021;
    let _Object6 = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object7 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_0 = require(dependencyMap[0]);
  closure_1 = require(dependencyMap[1]);
  const _module = require(dependencyMap[2]);
  if (!_module) {
    if (_module < null) {
      const obj2 = closure_4(undefined);
      if (obj2) {
        if (obj2.has(_module)) {
          value = obj2.get(_module);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj5 = Object.create(null);
      for (const key10044 in _module) {
        let tmp15 = key10044;
        if (key10044 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10044);
          } else {
            hasOwnPropertyResult = call(_module, key10044);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10044);
            }
            if (!ownPropertyDescriptor) {
              obj5[key10044] = _module[key10044];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult2 = Object.defineProperty(obj5, key10044, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj5.default = _module;
      value = obj5;
      if (obj2) {
        const result = obj2.set(_module, obj5);
        value = obj5;
      }
    }
    const obj6 = { default: null };
    obj6.default = _module;
    value = obj6;
  } else {
    value = _module;
  }
  closure_2 = value;
  closure_3 = require(dependencyMap[3]);
  closure_5 = function getActiveRoute() { /* body not rendered: F5166 */ };
  const items = [, ];
  items[0] = undefined;
  items[1] = {};
  closure_6 = items;
  closure_9 = function joinPaths() { /* body not rendered: F5167 */ };
  closure_10 = function createConfigItem() { /* body not rendered: F5168 */ };
  closure_11 = function createNormalizedConfigs() { /* body not rendered: F5169 */ };
}
