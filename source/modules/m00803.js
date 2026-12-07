module.exports = function f805(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F5820 */ };
    Object.defineProperty(exports, "default", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F5821 */ };
    Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
    const _module = require(300);
    const _module1 = require(59);
    const obj9 = { uiViewClassName: "RNSTabsScreenAndroid", directEventTypes: null, validAttributes: null };
    const obj10 = { topWillAppear: null, topDidAppear: null, topWillDisappear: null, topDidDisappear: null };
    obj10.topWillAppear = { registrationName: "onWillAppear" };
    obj10.topDidAppear = { registrationName: "onDidAppear" };
    obj10.topWillDisappear = { registrationName: "onWillDisappear" };
    obj10.topDidDisappear = { registrationName: "onDidDisappear" };
    obj9.directEventTypes = obj10;
    const ConditionallyIgnoredEventHandlers = require(110).ConditionallyIgnoredEventHandlers;
    const _module2 = require(79);
    let _default = _module2;
    if ("default" in _module2) {
      _default = _module2.default;
    }
    const obj11 = { screenKey: true, preventNativeSelection: true, title: true, badgeValue: true, tabBarItemTestID: true, tabBarItemAccessibilityLabel: true, specialEffects: true, drawableIconResourceName: true, imageIconResource: null, selectedDrawableIconResourceName: true, selectedImageIconResource: null, iconTinting: true, selectedIconTinting: true, standardAppearance: true };
    const obj12 = { process: null };
    obj12.process = _default;
    obj11.imageIconResource = obj12;
    const _module3 = require(79);
    let _default2 = _module3;
    if ("default" in _module3) {
      _default2 = _module3.default;
    }
    const obj13 = { process: null };
    obj13.process = _default2;
    obj11.selectedImageIconResource = obj13;
    HermesBuiltin.arraySpread(obj11, ConditionallyIgnoredEventHandlers({ onWillAppear: true, onDidAppear: true, onWillDisappear: true, onDidDisappear: true }));
    obj9.validAttributes = obj11;
    closure_0 = obj9;
    closure_1 = _module1.get("RNSTabsScreenAndroid", function() { /* body not rendered: F5822 */ });
  }
}
