module.exports = function f809(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp12;
    let tmp14;
    let tmp16;
    const obj = {};
    Object.defineProperty(obj, "Assets", { get: function Assets() {

  return closure_25;

}, set: undefined });
    Object.defineProperty(obj, "Background", { get: function Background() {

  return closure_0.Background;

}, set: undefined });
    Object.defineProperty(obj, "Badge", { get: function Badge() {

  return closure_1.Badge;

}, set: undefined });
    Object.defineProperty(obj, "Button", { get: function Button() {

  return closure_2.Button;

}, set: undefined });
    Object.defineProperty(obj, "Header", { get: function Header() {

  return closure_6.Header;

}, set: undefined });
    Object.defineProperty(obj, "HeaderBackButton", { get: function HeaderBackButton() {

  return closure_7.HeaderBackButton;

}, set: undefined });
    Object.defineProperty(obj, "HeaderBackContext", { get: function HeaderBackContext() {

  return closure_8.HeaderBackContext;

}, set: undefined });
    Object.defineProperty(obj, "HeaderBackground", { get: function HeaderBackground() {

  return closure_9.HeaderBackground;

}, set: undefined });
    Object.defineProperty(obj, "HeaderButton", { get: function HeaderButton() {

  return closure_10.HeaderButton;

}, set: undefined });
    Object.defineProperty(obj, "HeaderHeightContext", { get: function HeaderHeightContext() {

  return closure_11.HeaderHeightContext;

}, set: undefined });
    Object.defineProperty(obj, "HeaderShownContext", { get: function HeaderShownContext() {

  return closure_12.HeaderShownContext;

}, set: undefined });
    Object.defineProperty(obj, "HeaderTitle", { get: function HeaderTitle() {

  return closure_13.HeaderTitle;

}, set: undefined });
    Object.defineProperty(obj, "Label", { get: function Label() {

  return closure_16.Label;

}, set: undefined });
    Object.defineProperty(obj, "Lazy", { get: function Lazy() {

  return closure_17.Lazy;

}, set: undefined });
    Object.defineProperty(obj, "MissingIcon", { get: function MissingIcon() {

  return closure_18.MissingIcon;

}, set: undefined });
    Object.defineProperty(obj, "PlatformPressable", { get: function PlatformPressable() {

  return closure_19.PlatformPressable;

}, set: undefined });
    Object.defineProperty(obj, "ResourceSavingView", { get: function ResourceSavingView() {

  return closure_20.ResourceSavingView;

}, set: undefined });
    Object.defineProperty(obj, "SafeAreaProviderCompat", { get: function SafeAreaProviderCompat() {

  return closure_21.SafeAreaProviderCompat;

}, set: undefined });
    Object.defineProperty(obj, "Screen", { get: function Screen() {

  return closure_22.Screen;

}, set: undefined });
    Object.defineProperty(obj, "Text", { get: function Text() {

  return closure_23.Text;

}, set: undefined });
    Object.defineProperty(obj, "getDefaultHeaderHeight", { get: function getDefaultHeaderHeight() {

  return closure_4.getDefaultHeaderHeight;

}, set: undefined });
    Object.defineProperty(obj, "getDefaultSidebarWidth", { get: function getDefaultSidebarWidth() {

  return closure_3.getDefaultSidebarWidth;

}, set: undefined });
    Object.defineProperty(obj, "getHeaderTitle", { get: function getHeaderTitle() {

  return closure_5.getHeaderTitle;

}, set: undefined });
    Object.defineProperty(obj, "getLabel", { get: function getLabel() {

  return closure_15.getLabel;

}, set: undefined });
    Object.defineProperty(obj, "useFrameSize", { get: function useFrameSize() {

  return closure_24.useFrameSize;

}, set: undefined });
    Object.defineProperty(obj, "useHeaderHeight", { get: function useHeaderHeight() {

  return closure_14.useHeaderHeight;

}, set: undefined });
    for (const key10063 in obj) {
      let tmp19 = key10063;
      let _Object3 = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object4 = Object;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10063).get;
      let definePropertyResult1 = defineProperty(exports, key10063, obj1);
      continue;
    }
    const _module = require(808);
    if (!_module) {
      const obj8 = { default: null };
      obj8.default = _module;
      tmp8 = obj8;
    } else {
      tmp8 = _module;
    }
    const _module1 = require(810);
    if (!_module1) {
      const obj9 = { default: null };
      obj9.default = _module1;
      tmp10 = obj9;
    } else {
      tmp10 = _module1;
    }
    const _module2 = require(811);
    if (!_module2) {
      const obj10 = { default: null };
      obj10.default = _module2;
      tmp12 = obj10;
    } else {
      tmp12 = _module2;
    }
    const _module3 = require(812);
    if (!_module3) {
      const obj11 = { default: null };
      obj11.default = _module3;
      tmp14 = obj11;
    } else {
      tmp14 = _module3;
    }
    const _module4 = require(813);
    if (!_module4) {
      const obj12 = { default: null };
      obj12.default = _module4;
      tmp16 = obj12;
    } else {
      tmp16 = _module4;
    }
    closure_0 = require(814);
    closure_1 = require(815);
    closure_2 = require(817);
    closure_3 = require(823);
    closure_4 = require(824);
    closure_5 = require(825);
    closure_6 = require(826);
    closure_7 = require(832);
    closure_8 = require(845);
    closure_9 = require(839);
    closure_10 = require(837);
    closure_11 = require(846);
    closure_12 = require(841);
    closure_13 = require(843);
    closure_14 = require(847);
    closure_15 = require(848);
    closure_16 = require(849);
    closure_17 = require(850);
    closure_18 = require(851);
    closure_19 = require(821);
    closure_20 = require(852);
    closure_21 = require(853);
    closure_22 = require(855);
    closure_23 = require(822);
    closure_24 = require(830);
    const _module5 = require(857);
    closure_129_0 = _module5;
    closure_129_1 = exports;
    const _Object2 = Object;
    const keys = Object.keys(_module5);
    const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_1;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10692 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
    const items = [, , , , ];
    items[0] = tmp10.default;
    items[1] = tmp8.default;
    items[2] = tmp16.default;
    items[3] = tmp14.default;
    items[4] = tmp12.default;
    closure_25 = items;
  }
}
