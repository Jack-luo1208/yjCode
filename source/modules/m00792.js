module.exports = function f794(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  closure_2 = function useTransitionProgress() {

  let context;
  try {
    context = closure_0.useContext(closure_1.default);
  } catch (e) {
    if (context >= undefined) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Couldn't find values for transition progress. Are you inside a screen in Native Stack?");
      throw error;
    } else {
      return context;
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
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

  try {
    closure_0 = arg0;
  } catch (e) {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp5 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10690 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp5, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(758);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp7 = obj4;
  } else {
    tmp7 = _module1;
  }
  closure_1 = tmp7;
}
