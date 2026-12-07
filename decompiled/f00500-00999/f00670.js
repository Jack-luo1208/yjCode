function f670(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let value;
  closure_5 = function _getRequireWildcardCache() { /* body not rendered: F5187 */ };
  closure_6 = function getStateFromPath() { /* body not rendered: F5188 */ };
  function prepareConfigResources() { /* body not rendered: F5189 */ }
  closure_7 = prepareConfigResources;
  const obj = { enumerable: true, get() { /* body not rendered: F5190 */ } };
  Object.defineProperty(exports, "getStateFromPath", obj);
  closure_0 = require(dependencyMap[0]);
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  const _module = require(dependencyMap[3]);
  if (!_module) {
    if (_module < null) {
      const obj2 = closure_5(undefined);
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
      const obj1 = Object.create(null);
      for (const key10041 in _module) {
        let tmp14 = key10041;
        if (key10041 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10041);
          } else {
            hasOwnPropertyResult = call(_module, key10041);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10041);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10041] = _module[key10041];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult2 = Object.defineProperty(obj1, key10041, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = _module;
      value = obj1;
      if (obj2) {
        const result = obj2.set(_module, obj1);
        value = obj1;
      }
    }
    const obj4 = { default: null };
    obj4.default = _module;
    value = obj4;
  } else {
    value = _module;
  }
  closure_3 = value;
  closure_4 = require(dependencyMap[4]);
  const items = [, ];
  items[0] = undefined;
  items[1] = prepareConfigResources();
  closure_8 = function joinPaths() { /* body not rendered: F5191 */ };
  closure_9 = function matchAgainstConfigs() { /* body not rendered: F5192 */ };
  closure_10 = function createNormalizedConfigs() { /* body not rendered: F5193 */ };
  closure_11 = function createConfigItem() { /* body not rendered: F5194 */ };
  closure_12 = function findParseConfigForRoute() { /* body not rendered: F5195 */ };
  closure_13 = function findInitialRoute() { /* body not rendered: F5196 */ };
  closure_14 = function createStateObject() { /* body not rendered: F5197 */ };
  closure_15 = function createNestedStateObject() { /* body not rendered: F5198 */ };
}
