module.exports = function f1037(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let createSlot;
  let createSlottable;
  try {
    createSlot = function createSlot() { /* body not rendered: F6874 */ };
    closure_7 = createSlot;
    createSlottable = function createSlottable() { /* body not rendered: F6875 */ };
    closure_10 = createSlottable;
  } catch (e) {
    let obj8;
    let definePropertyResult2;
    function mergeProps() { /* body not rendered: F6876 */ }
    closure_13 = mergeProps;
    function useUnwrappedLazy() { /* body not rendered: F6881 */ }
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
    obj1.Root = function Root() { /* body not rendered: F6885 */ };
    obj1.Slot = function Slot() { /* body not rendered: F6886 */ };
    obj1.Slottable = function Slottable() { /* body not rendered: F6887 */ };
    obj1.createSlot = function createSlot() { /* body not rendered: F6888 */ };
    obj1.createSlottable = function createSlottable() { /* body not rendered: F6889 */ };
    for (const key10030 in obj1) {
      let tmp23 = key10030;
      let obj7 = { get: null, enumerable: true };
      obj7.get = obj1[key10030];
      let definePropertyResult = defineProperty(obj, key10030, obj7);
      continue;
    }
    function __copyProps() { /* body not rendered: F6884 */ }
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
    function isSlottable() { /* body not rendered: F6878 */ }
    function isLazyComponent() { /* body not rendered: F6879 */ }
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
    closure_12 = defineProperty(function() { /* body not rendered: F6890 */ }, "name", { value: "getSlottableElementFromSlottable", configurable: true });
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
