function f879(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() { /* body not rendered: F6122 */ };
  closure_3 = function _reactnative() { /* body not rendered: F6123 */ };
  closure_12 = function convertTabPropsToOptions() { /* body not rendered: F6125 */ };
  closure_13 = function isNativeTabTrigger() { /* body not rendered: F6126 */ };
  const obj = {};
  Object.defineProperty(obj, "NativeTabTrigger", { get: function NativeTabTrigger() { /* body not rendered: F6127 */ }, set: undefined });
  Object.defineProperty(obj, "convertTabPropsToOptions", { get: function convertTabPropsToOptions() { /* body not rendered: F6128 */ }, set: undefined });
  Object.defineProperty(obj, "isNativeTabTrigger", { get: function isNativeTabTrigger() { /* body not rendered: F6129 */ }, set: undefined });
  for (const key10023 in obj) {
    let tmp3 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  class NativeTabTriggerImpl {
    constructor(arg0) {
      closure_0 = global;
      closure_1 = closure_6.useRoute();
      closure_2 = closure_6.useNavigation();
      isPreview = closure_4.useIsPreview();
      closure_3 = isPreview;
      useResult = closure_2().use(closure_5.NavigatorTypeContext);
      closure_4 = useResult;
      items = [, , ];
      items[0] = global;
      items[1] = isPreview;
      items[2] = useResult;
      focusEffect = closure_7.useFocusEffect(closure_2().useCallback(() => { /* body not rendered: F9223 */ }, items));
      return null;
    }
  }
  closure_4 = require(dependencyMap[2]);
  closure_5 = require(dependencyMap[3]);
  closure_6 = require(dependencyMap[4]);
  closure_7 = require(dependencyMap[5]);
  closure_8 = require(dependencyMap[6]);
  const _module = require(dependencyMap[7]);
  closure_9 = _module;
  closure_10 = require(dependencyMap[8]);
  const obj4 = { Label: _module.NativeTabsTriggerLabel, Icon: _module.NativeTabsTriggerIcon, Badge: _module.NativeTabsTriggerBadge, VectorIcon: _module.NativeTabsTriggerVectorIcon };
  closure_11 = Object.assign(NativeTabTriggerImpl, obj4);
}
