module.exports = function f916(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const obj = {};
    Object.defineProperty(obj, "FadeTransition", { get: function FadeTransition() { /* body not rendered: F6329 */ }, set: undefined });
    Object.defineProperty(obj, "ShiftTransition", { get: function ShiftTransition() { /* body not rendered: F6330 */ }, set: undefined });
    for (const key10015 in obj) {
      let tmp9 = key10015;
      let _Object2 = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object3 = Object;
      let defineProperty2 = Object.defineProperty;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
      let defineProperty2Result = defineProperty2(exports, key10015, obj1);
      continue;
    }
    const _module = require(913);
    const _module1 = require(915);
    const obj5 = { transitionSpec: null, sceneStyleInterpolator: null };
    obj5.transitionSpec = _module1.FadeSpec;
    obj5.sceneStyleInterpolator = _module.forFade;
    closure_0 = obj5;
    const obj6 = { transitionSpec: null, sceneStyleInterpolator: null };
    obj6.transitionSpec = _module1.ShiftSpec;
    obj6.sceneStyleInterpolator = _module.forShift;
    closure_1 = obj6;
  }
}
