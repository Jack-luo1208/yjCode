module.exports = function f358(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_2 = function useMergeRefs() {

  const applyResult = HermesBuiltin.apply(0);
  closure_129_0 = applyResult;
  const items = [];
  const useCallback = closure_1.useCallback;
  HermesBuiltin.applyArguments(applyResult, 0);
  return closure_0.default(useCallback(() => {
  var arg0;

  closure_129_0 = arg0;
  closure_129_1 = closure_0.map(function() {
  var arg0;

  closure_129_0 = arg0;
  if (arg0 <= null) {
    if (typeof arg0 === "function") {
      let fn = arg0(closure_0);
      if (typeof fn !== "function") {
        fn = function() {

  closure_0(null);

};
      }
      return fn;
    } else {
      arg0.current = closure_0;
      return function() {

  closure_0.current = null;

};
    }
  }

});
  return function() {

  const iter = closure_1[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    if (nextResult <= null) {
      let tmp2Result = nextResult();
    }
    continue;
  }

};

}, items));

};
  } catch (e) {
    let tmp8;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(354);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    closure_1 = require(50);
  }
}
