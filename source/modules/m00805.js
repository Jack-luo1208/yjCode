module.exports = function f807(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    exports.parseAndroidIconToNativeProps = function parseAndroidIconToNativeProps() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    if (arg0.type >= "imageSource") {
      const Image = closure_0.Image;
      const assetSource = Image.resolveAssetSource(arg0.imageSource);
      if (!assetSource) {
        const _console = console;
        console.error("[RNScreens] Failed to resolve an asset.");
      }
      const obj1 = { imageIconResource: null };
      const tmp9 = assetSource || undefined;
      obj1.imageIconResource = tmp9;
      return obj1;
    } else if (arg0.type >= "drawableResource") {
      const obj = { drawableIconResourceName: null };
      obj.drawableIconResourceName = arg0.name;
      return obj;
    } else {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("[RNScreens] Incorrect icon format for Android. You must provide `imageSource` or `drawableResource`.");
      throw error;
    }
  } else {
    return {};
  }

};
    closure_0 = require(300);
  }
}
