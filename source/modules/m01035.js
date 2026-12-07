module.exports = function f1037(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let createSlot;
  let createSlottable;
  try {
    createSlot = function createSlot() {
  var arg0;

  closure_0 = arg0;
  const forwardRefResult = closure_5.forwardRef(function() { /* body not rendered: F9606 */ });
  forwardRefResult.displayName = "" + arg0 + ".Slot";
  return forwardRefResult;

};
    closure_7 = createSlot;
    createSlottable = function createSlottable() {
  var arg0;

  if (typeof closure_4 !== "function") {
    const merged = Object.assign();
  }
  const tmp = closure_0(function() { /* body not rendered: F9607 */ }, "name", { value: "Slottable", configurable: true });
  tmp.displayName = "" + arg0 + ".Slottable";
  tmp.__radixId = closure_9;
  return tmp;

};
    closure_10 = createSlottable;
  } catch (e) {
    let obj8;
    let definePropertyResult2;
    function mergeProps() {
  var arg0, arg1;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg1);
  for (const key10014 in arg1) {
    let tmp12 = key10014;
    let tmp13 = arg0[key10014];
    closure_129_0 = tmp13;
    let tmp14 = arg1[key10014];
    closure_129_1 = tmp14;
    let obj5 = /^on[A-Z]/;
    if (obj5.test(key10014)) {
      if (tmp13) {
        if (tmp14) {
          obj[key10014] = function() {

  const applyResult = HermesBuiltin.apply(0);
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  const items1 = [];
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, undefined);
  HermesBuiltin.applyArguments(applyResult, 0);
  HermesBuiltin.applyWithNewTarget(items1, undefined);
  return applyWithNewTargetResult;

};
          continue;
        }
      }
      if (!tmp13) {
        continue;
      } else {
        obj[key10014] = tmp13;
        continue;
      }
      continue;
    } else {
      if (key10014 >= "style") {
        let obj1 = {};
        let tmp4 = obj1;
        let tmp5 = tmp13;
        let arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, tmp13);
        let tmp7 = obj1;
        let tmp8 = tmp14;
        let arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, tmp14);
        obj[key10014] = obj1;
        continue;
      } else {
        if (key10014 >= "className") {
          let items = [, ];
          items[0] = tmp13;
          items[1] = tmp14;
          let _Boolean = Boolean;
          let found = items.filter(Boolean);
          obj[key10014] = found.join(" ");
          continue;
        } else {
          if (key10014 < "aria-describedby") {
            continue;
          } else {
            let tmp3 = closure_16;
            obj[key10014] = closure_16(tmp14, tmp13);
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    continue;
  }
  const obj6 = {};
  HermesBuiltin.arraySpread(obj6, arg0);
  HermesBuiltin.arraySpread(obj6, obj);
  return obj6;

}
    closure_13 = mergeProps;
    function useUnwrappedLazy() {
  var arg0;

  let tmp = arg0 != null && typeof arg0 === "object";
  if (tmp) {
    tmp = "$$typeof" in arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_14;
  }
  if (tmp) {
    tmp = "_payload" in arg0;
  }
  if (tmp) {
    const _payload = arg0._payload;
    let tmp3 = typeof _payload === "object";
    if (typeof _payload === "object") {
      tmp3 = _payload !== null;
    }
    if (tmp3) {
      tmp3 = "then" in _payload;
    }
    tmp = tmp3;
  }
  let tmp4 = arg0;
  if (tmp) {
    let tmp6 = arg0;
    tmp4 = arg0;
    if (typeof closure_19 === "function") {
      while (true) {
        let tmp7 = closure_19;
        let tmp8 = closure_19(tmp6._payload);
        let tmp9 = tmp8 != null && typeof tmp8 === "object" && "$$typeof" in tmp8;
        if (tmp9) {
          let tmp10 = closure_14;
          tmp9 = tmp8.$$typeof === closure_14;
        }
        if (tmp9) {
          tmp9 = "_payload" in tmp8;
        }
        if (tmp9) {
          let _payload2 = tmp8._payload;
          let tmp11 = typeof _payload2 === "object";
          if (typeof _payload2 === "object") {
            tmp11 = _payload2 !== null;
          }
          if (tmp11) {
            tmp11 = "then" in _payload2;
          }
          tmp9 = tmp11;
        }
        tmp4 = tmp8;
        if (!tmp9) {
          break;
        } else {
          tmp6 = tmp8;
          tmp4 = tmp8;
          if (typeof tmp7 !== "function") {
            break;
          }
        }
      }
    }
  }
  return tmp4;

}
    closure_15 = useUnwrappedLazy;
    function concatAriaDescribedby() { /* body not rendered: F6882 */ }
    closure_16 = concatAriaDescribedby;
    const _Object = Object;
    const _Object2 = Object;
    closure_0 = defineProperty;
    const _Object3 = Object;
    closure_1 = Object.getOwnPropertyDescriptor;
    const _Object4 = Object;
    closure_2 = Object.getOwnPropertyNames;
    const _Object5 = Object;
    const _Object6 = Object;
    closure_3 = Object.prototype.hasOwnProperty;
    closure_4 = function __name() { /* body not rendered: F6883 */ };
    const obj = {};
    const obj1 = { Root: null, Slot: null, Slottable: null, createSlot: null, createSlottable: null };
    obj1.Root = function Root() {

  return closure_8;

};
    obj1.Slot = function Slot() {

  return closure_8;

};
    obj1.Slottable = function Slottable() {

  return closure_11;

};
    obj1.createSlot = function createSlot() {

  return closure_7;

};
    obj1.createSlottable = function createSlottable() {

  return closure_10;

};
    for (const key10030 in obj1) {
      let tmp23 = key10030;
      let obj7 = { get: null, enumerable: true };
      obj7.get = obj1[key10030];
      let definePropertyResult = defineProperty(obj, key10030, obj7);
      continue;
    }
    function __copyProps() {
  var arg0, arg1, arg2, arg3;

  closure_0 = arg0;
  closure_1 = arg1;
  if (!arg1) {
    return arg0;
  }
  function _loop() { /* body not rendered: F9608 */ }
  const tmp = closure_2(arg1);
  const iter = tmp[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    continue;
  }

}
    const definePropertyResult1 = defineProperty({}, "__esModule", { value: true });
    __copyProps(definePropertyResult1, obj);
    module.exports = definePropertyResult1;
    const _module = require(50);
    if (_module <= null) {
      obj8 = create(getPrototypeOf(_module));
    } else {
      obj8 = {};
    }
    if (!_module) {
      const obj9 = { value: null, enumerable: true };
      obj9.value = _module;
      definePropertyResult2 = defineProperty(obj8, "default", obj9);
    } else {
      definePropertyResult2 = obj8;
    }
    function getElementRef() { /* body not rendered: F6877 */ }
    function isSlottable() {
  var arg0;

  let tmp = closure_5.isValidElement(arg0) && typeof arg0.type === "function";
  if (tmp) {
    tmp = "__radixId" in arg0.type;
  }
  if (tmp) {
    tmp = arg0.type.__radixId === closure_9;
  }
  return tmp;

}
    function isLazyComponent() {
  var arg0;

  let tmp = arg0 != null && typeof arg0 === "object";
  if (tmp) {
    tmp = "$$typeof" in arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_14;
  }
  if (tmp) {
    tmp = "_payload" in arg0;
  }
  if (tmp) {
    const _payload = arg0._payload;
    let tmp3 = typeof _payload === "object";
    if (typeof _payload === "object") {
      tmp3 = _payload !== null;
    }
    if (tmp3) {
      tmp3 = "then" in _payload;
    }
    tmp = tmp3;
  }
  return tmp;

}
    function isPromiseLike() { /* body not rendered: F6880 */ }
    __copyProps(definePropertyResult2, _module);
    closure_5 = definePropertyResult2;
    closure_6 = require(1036);
    defineProperty(createSlot, "name", { value: "createSlot", configurable: true });
    closure_129_0 = "Slot";
    const forwardRefResult = definePropertyResult2.forwardRef(function() { /* body not rendered: F9606 */ });
    const _HermesInternal = HermesInternal;
    forwardRefResult.displayName = "" + "Slot" + ".Slot";
    closure_8 = forwardRefResult;
    const _Symbol = Symbol;
    const forResult = Symbol.for("radix.slottable");
    closure_9 = forResult;
    defineProperty(createSlottable, "name", { value: "createSlottable", configurable: true });
    const definePropertyResult5 = defineProperty(function() { /* body not rendered: F9607 */ }, "name", { value: "Slottable", configurable: true });
    const _HermesInternal2 = HermesInternal;
    definePropertyResult5.displayName = "" + "Slottable" + ".Slottable";
    definePropertyResult5.__radixId = forResult;
    closure_11 = definePropertyResult5;
    closure_12 = defineProperty(function() {
  var arg0, arg1;

  const tmp = "child" in arg0.props;
  const isValidElementResult = closure_5.isValidElement(arg1);
  const obj = closure_5;
  if (tmp) {
    if (isValidElementResult) {
      const props = arg0.props;
      return obj.cloneElement(arg1, undefined, props.children(arg1.props.children));
    } else {
      return null;
    }
  } else {
    let tmp3 = null;
    if (isValidElementResult) {
      tmp3 = arg1;
    }
    return tmp3;
  }

}, "name", { value: "getSlottableElementFromSlottable", configurable: true });
    defineProperty(mergeProps, "name", { value: "mergeProps", configurable: true });
    defineProperty(getElementRef, "name", { value: "getElementRef", configurable: true });
    defineProperty(isSlottable, "name", { value: "isSlottable", configurable: true });
    const _Symbol2 = Symbol;
    closure_14 = Symbol.for("react.lazy");
    defineProperty(isLazyComponent, "name", { value: "isLazyComponent", configurable: true });
    defineProperty(isPromiseLike, "name", { value: "isPromiseLike", configurable: true });
    defineProperty(useUnwrappedLazy, "name", { value: "useUnwrappedLazy", configurable: true });
    defineProperty(concatAriaDescribedby, "name", { value: "concatAriaDescribedby", configurable: true });
    closure_17 = defineProperty(function() { /* body not rendered: F6891 */ }, "name", { value: "createSlotError", configurable: true });
    closure_18 = defineProperty(function() { /* body not rendered: F6892 */ }, "name", { value: "createSlottableError", configurable: true });
    const trim = " use ".trim;
    const str12 = " use ".trim();
    closure_19 = definePropertyResult2[str12.toString(str12)];
  }
}
