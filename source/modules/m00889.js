module.exports = function f891(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function appendIconOptions() {
  var arg0, arg1;

  if ("drawable" in arg1) {
    if (arg1.drawable) {
      if ("md" in arg1) {
        const _console = console;
        console.warn("Both `md` and `drawable` props are provided to NativeTabs.Trigger.Icon. `drawable` will take precedence on Android platform.");
      }
      closure_1.applyIconStates(arg0, arg1.drawable, () => { /* body not rendered: F9244 */ }, arg1.renderingMode);
    }
    closure_1.applySelectedColor(arg0, arg1.selectedColor);
  }
  if ("md" in arg1) {
    if (arg1.md) {
      closure_1.applyIconStates(arg0, arg1.md, closure_0.convertMaterialIconNameToImageSource, arg1.renderingMode);
    }
  }
  if ("src" in arg1) {
    if (arg1.src) {
      closure_1.applyIconSrcOptions(arg0, arg1.src, arg1.renderingMode);
    }
  }

};
  closure_4 = function convertOptionsIconToScreensPropsIcon() {
  var arg0;

  const tmp2 = arg0;
  if (tmp2) {
    let renderingMode = arg0.renderingMode;
    if (renderingMode) {
      const obj = { tinting: null };
      obj.tinting = closure_2[arg0.renderingMode];
      renderingMode = obj;
    }
    if ("drawable" in arg0) {
      if (arg0.drawable) {
        const obj1 = { platform: "android", icon: null };
        const obj6 = { type: "drawableResource", name: null };
        obj6.name = arg0.drawable;
        HermesBuiltin.arraySpread(obj6, renderingMode);
        obj1.icon = obj6;
        return obj1;
      }
    }
    if ("src" in arg0) {
      if (arg0.src) {
        const obj7 = { platform: "android", icon: null };
        const obj8 = { type: "imageSource", imageSource: null };
        obj8.imageSource = arg0.src;
        HermesBuiltin.arraySpread(obj8, renderingMode);
        obj7.icon = obj8;
        return obj7;
      }
    }
  }

};
  const obj = {};
  Object.defineProperty(obj, "appendIconOptions", { get: function appendIconOptions() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "convertOptionsIconToScreensPropsIcon", { get: function convertOptionsIconToScreensPropsIcon() {

  return closure_4;

}, set: undefined });
  for (const key10017 in obj) {
    let tmp2 = key10017;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10017).get;
    let definePropertyResult1 = defineProperty(exports, key10017, obj1);
    continue;
  }
  closure_0 = require(890);
  closure_1 = require(893);
  closure_2 = { template: "tinted", original: "original" };
}
