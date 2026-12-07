module.exports = function f899(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_3 = function Redirect() {
  var arg0;

  ({ href: closure_129_0, relativeToDirectory: closure_129_1, withAnchor: closure_129_2 } = arg0);
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  closure_129_3 = closure_0.useRouter();
  closure_129_4 = closure_2.useIsPreview();
  const focusEffect = closure_1.useFocusEffect(function() {

  const tmp = closure_4;
  if (!tmp) {
    const obj = { relativeToDirectory: null, withAnchor: null };
    obj.relativeToDirectory = closure_1;
    obj.withAnchor = closure_2;
    const replaced = closure_3.replace(closure_0, obj);
  }

});
  return null;

};
  } catch (e) {
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "Redirect", obj);
    closure_0 = require(898);
    closure_1 = require(879);
    closure_2 = require(878);
  }
}
