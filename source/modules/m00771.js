module.exports = function f773(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "EdgeInsetApplicationContext", obj);
  exports.useEdgeInsetApplication = function useEdgeInsetApplication() {
  var arg0, arg1, arg2, arg3, arg4;

  let bottomDisabled;
  let leftDisabled;
  let rightDisabled;
  const context = closure_0.useContext(closure_2);
  const topAlreadyApplied = context.topAlreadyApplied;
  closure_129_0 = topAlreadyApplied;
  ({ leftDisabled, rightDisabled, bottomDisabled } = context);
  const experiment = closure_1.featureFlags.experiment;
  let flag;
  const obj = closure_0;
  if (experiment != null) {
    flag = experiment.androidLegacyTopInsetBehavior;
  }
  if (flag > null) {
    flag = false;
  }
  let tmp2 = flag;
  if (!tmp2) {
    tmp2 = !topAlreadyApplied && arg0;
    const tmp3 = !topAlreadyApplied && arg0;
  }
  closure_129_1 = tmp2;
  let tmp4 = tmp2;
  if (tmp4) {
    tmp4 = !arg1;
  }
  if (!leftDisabled) {
    leftDisabled = arg2;
  }
  closure_129_2 = leftDisabled;
  if (!rightDisabled) {
    rightDisabled = arg3;
  }
  closure_129_3 = rightDisabled;
  if (!bottomDisabled) {
    bottomDisabled = arg4;
  }
  closure_129_4 = bottomDisabled;
  const items = [, , , , ];
  items[0] = topAlreadyApplied;
  items[1] = tmp2;
  items[2] = leftDisabled;
  items[3] = rightDisabled;
  items[4] = bottomDisabled;
  const obj1 = { appliesTopInset: tmp4, consumeLeftInset: !leftDisabled, consumeRightInset: !rightDisabled, consumeBottomInset: !bottomDisabled, useLegacyBehavior: flag, nextContextValue: obj.useMemo(function() {

  return { topAlreadyApplied: closure_0 || closure_1, leftDisabled: closure_2, rightDisabled: closure_3, bottomDisabled: closure_4 };

}, items) };
  return obj1;

};
  const _module = require(50);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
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
      obj.get = function get() { /* body not rendered: F10682 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  closure_0 = obj2;
  closure_1 = require(766);
  closure_2 = obj2.createContext({ topAlreadyApplied: false, leftDisabled: false, rightDisabled: false, bottomDisabled: false });
}
