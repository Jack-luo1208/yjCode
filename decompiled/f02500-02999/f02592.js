function f2592(arg0) {
  closure_0 = arg0;
  function define() { /* body not rendered: F7875 */ }
  closure_5 = define;
  closure_6 = function tryCatch() { /* body not rendered: F7877 */ };
  class Generator {
    constructor() {
      return;
    }
  }
  closure_12 = Generator;
  class GeneratorFunction {
    constructor() {
      return;
    }
  }
  closure_13 = GeneratorFunction;
  class GeneratorFunctionPrototype {
    constructor() {
      return;
    }
  }
  closure_14 = GeneratorFunctionPrototype;
  class AsyncIterator {
    constructor(arg0, arg1) {
      closure_0 = arg0;
      closure_1 = arg1;
      obj = { value: function enqueue() { /* body not rendered: F10235 */ } };
      tmp = closure_2(this, "_invoke", obj);
      return;
    }
  }
  closure_16 = AsyncIterator;
  closure_17 = function maybeInvokeDelegate() { /* body not rendered: F7883 */ };
  closure_18 = function pushTryEntry() { /* body not rendered: F7884 */ };
  closure_19 = function resetTryEntry() { /* body not rendered: F7885 */ };
  class Context {
    constructor(arg0) {
      items = [];
      items[0] = { tryLoc: "root" };
      this.tryEntries = items;
      item = arg0.forEach(closure_1_18, this);
      resetResult = this.reset(true);
      return;
    }
  }
  closure_20 = Context;
  closure_21 = function doneResult() { /* body not rendered: F7888 */ };
  const hasOwnProperty = prototype.hasOwnProperty;
  closure_1 = hasOwnProperty;
  const tmp2 = Object.defineProperty || (() => { /* body not rendered: F7889 */ });
  closure_2 = tmp2;
  const tmp3 = typeof Symbol === "function" ? Symbol : {};
  closure_3 = tmp3.iterator || "@@iterator";
  closure_4 = tmp3.toStringTag || "@@toStringTag";
  const tmp5 = tmp3.asyncIterator || "@@asyncIterator";
  define({}, "");
  while (true) {
    let tmp10;
    function values() { /* body not rendered: F7887 */ }
    arg0.wrap = function wrap() { /* body not rendered: F7876 */ };
    let str = "suspendedStart";
    closure_7 = "suspendedStart";
    let str2 = "suspendedYield";
    closure_8 = "suspendedYield";
    class Generator {
      constructor() {
        return;
      }
    }
    closure_9 = "executing";
    class GeneratorFunction {
      constructor() {
        return;
      }
    }
    closure_10 = "completed";
    class GeneratorFunctionPrototype {
      constructor() {
        return;
      }
    }
    let obj = {};
    class AsyncIterator {
      constructor(arg0, arg1) {
        closure_0 = arg0;
        closure_1 = arg1;
        obj = { value: function enqueue() { /* body not rendered: F10235 */ } };
        tmp = closure_2(this, "_invoke", obj);
        return;
      }
    }
    let _Object = Object;
    let prototypeOf = getPrototypeOf;
    if (!prototypeOf) {
      break;
    } else {
      prototypeOf = getPrototypeOf(getPrototypeOf(values([])));
      break;
    }
    class Context {
      constructor(arg0) {
        items = [];
        items[0] = { tryLoc: "root" };
        this.tryEntries = items;
        item = arg0.forEach(closure_1_18, this);
        resetResult = this.reset(true);
        return;
      }
    }
    if (prototypeOf) {
      tmp10 = obj;
      if (prototypeOf < prototype) {
        let call = hasOwnProperty.call;
        tmp10 = obj;
        if (tmp == call ? hasOwnProperty(tmp4) : call(prototypeOf, tmp4)) {
          tmp10 = prototypeOf;
        }
      }
    }
    function defineIteratorMethods() { /* body not rendered: F7881 */ }
    let _Object2 = Object;
    let obj1 = Object.create(tmp10);
    Generator.prototype = obj1;
    GeneratorFunctionPrototype.prototype = obj1;
    closure_15 = obj1;
    GeneratorFunction.prototype = GeneratorFunctionPrototype;
    let obj5 = { value: null, configurable: true };
    obj5.value = GeneratorFunctionPrototype;
    let str3 = "constructor";
    let tmp2Result = tmp2(obj1, "constructor", obj5);
    let obj6 = { value: null, configurable: true };
    obj6.value = GeneratorFunction;
    let tmp2Result1 = tmp2(GeneratorFunctionPrototype, "constructor", obj6);
    let str4 = "GeneratorFunction";
    GeneratorFunction.displayName = tmp8(GeneratorFunctionPrototype, tmp6, "GeneratorFunction");
    arg0.isGeneratorFunction = function isGeneratorFunction() { /* body not rendered: F7892 */ };
    arg0.mark = function mark() { /* body not rendered: F7893 */ };
    arg0.awrap = function awrap() { /* body not rendered: F7894 */ };
    let num = 0;
    let result = defineIteratorMethods(AsyncIterator.prototype);
    let tmp8Result = tmp8(AsyncIterator.prototype, tmp5, function() { /* body not rendered: F7895 */ });
    arg0.AsyncIterator = AsyncIterator;
    arg0.async = function async() { /* body not rendered: F7896 */ };
    let result1 = defineIteratorMethods(obj1);
    let str5 = "Generator";
    let tmp8Result1 = tmp8(obj1, tmp6, "Generator");
    let tmp8Result2 = tmp8(obj1, tmp4, () => { /* body not rendered: F7897 */ });
    let str6 = "toString";
    let tmp8Result3 = tmp8(obj1, "toString", function() { /* body not rendered: F7898 */ });
    arg0.keys = function keys() { /* body not rendered: F7899 */ };
    arg0.values = values;
    let obj7 = { constructor: null, reset: null, stop: null, dispatchException: null, abrupt: null, complete: null, finish: null, catch: null, delegateYield: null };
    obj7.constructor = Context;
    obj7.reset = function reset() { /* body not rendered: F7900 */ };
    obj7.stop = function stop() { /* body not rendered: F7901 */ };
    obj7.dispatchException = function dispatchException() { /* body not rendered: F7902 */ };
    obj7.abrupt = function abrupt() { /* body not rendered: F7903 */ };
    obj7.complete = function complete() { /* body not rendered: F7904 */ };
    obj7.finish = function finish() { /* body not rendered: F7905 */ };
    obj7.catch = function catch_() { /* body not rendered: F7906 */ };
    obj7.delegateYield = function delegateYield() { /* body not rendered: F7907 */ };
    Context.prototype = obj7;
    return arg0;
  }
}
