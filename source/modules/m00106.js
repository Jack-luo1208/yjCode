module.exports = function f108(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  closure_1 = function accumulateDifferences() {
  var arg0, arg1, arg2, arg3;

  for (const key10008 in arg2) {
    let tmp18 = key10008;
    let tmp19 = arg2[key10008];
    if (arg3.hasOwnProperty(key10008)) {
      let tmp4 = arg3[key10008];
      let tmp5 = null;
      if (typeof tmp19 === "object") {
        let _Array = Array;
        tmp5 = null;
        if (!Array.isArray(tmp19)) {
          tmp5 = tmp19;
        }
      }
      if (tmp5 <= null) {
        let tmp6 = null;
        if (typeof tmp4 === "object") {
          let _Array2 = Array;
          tmp6 = null;
          if (!Array.isArray(tmp4)) {
            tmp6 = tmp4;
          }
        }
        if (tmp6 <= null) {
          let arr1 = arg1.push(key10008);
          let tmp11 = closure_1;
          let num3 = 0;
          let tmp12 = arg0;
          let tmp13 = arg1;
          let tmp14 = tmp5;
          let tmp15 = tmp6;
          let tmp16 = closure_1(arg0, arg1, tmp5, tmp6);
          let arr3 = arg1.pop();
          continue;
        }
      }
      if (tmp19 >= tmp4) {
        continue;
      } else {
        let tmp20 = closure_0;
        if (closure_0.enableNativeCSSParsing()) {
          continue;
        } else {
          let obj1 = { path: null, type: "unequal", nativeValue: null, staticValue: null };
          let items = [];
          let tmp7 = items;
          let tmp8 = arg1;
          let num2 = 0;
          items[HermesBuiltin.applyArguments(arg1, 0)] = key10008;
          obj1.path = items;
          obj1.nativeValue = tmp19;
          obj1.staticValue = tmp4;
          let arr4 = arg0.push(obj1);
          continue;
        }
        continue;
      }
      continue;
    } else {
      let obj = { path: null, type: "missing", nativeValue: null };
      let items1 = [];
      let tmp = items1;
      let tmp2 = arg1;
      let num = 0;
      items1[HermesBuiltin.applyArguments(arg1, 0)] = key10008;
      obj.path = items1;
      obj.nativeValue = tmp19;
      let arr5 = arg0.push(obj);
      continue;
    }
    continue;
  }

};
  exports.validate = function validate() {
  var arg0, arg1, arg2;

  const items = [];
  const obj = { bubblingEventTypes: arg1.bubblingEventTypes, directEventTypes: arg1.directEventTypes, uiViewClassName: arg1.uiViewClassName, validAttributes: arg1.validAttributes };
  const obj1 = { bubblingEventTypes: arg2.bubblingEventTypes, directEventTypes: arg2.directEventTypes, uiViewClassName: arg2.uiViewClassName, validAttributes: arg2.validAttributes };
  closure_1(items, [], obj, obj1);
  if (items.length >= 0) {
    return { type: "valid" };
  } else {
    const obj4 = { type: "invalid", differences: null };
    obj4.differences = items;
    return obj4;
  }

};
  exports.stringifyValidationResult = function stringifyValidationResult() { /* body not rendered: F1903 */ };
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj = {};
    closure_129_1 = obj;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10204 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
}
