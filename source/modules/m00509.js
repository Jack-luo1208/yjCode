module.exports = function f511(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4468 */ };
    Object.defineProperty(exports, "default", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F4469 */ };
    Object.defineProperty(exports, "version", obj1);
    class ReactNativeVersion {
      static getVersionString() {
        ({ major, minor, patch } = this);
        str = "";
        if (this.prerelease != null) {
          tmp = globalThis;
          _HermesInternal = HermesInternal;
          str2 = "-";
          str = "-" + this.prerelease;
        }
        return "" + major + "." + minor + "." + patch + str;
      }
    }
    const prototype = ReactNativeVersion.prototype;
    ReactNativeVersion.major = 0;
    ReactNativeVersion.minor = 88;
    ReactNativeVersion.patch = 1;
    ReactNativeVersion.prerelease = null;
    closure_0 = ReactNativeVersion;
    const obj4 = { major: null, minor: null, patch: null, prerelease: null };
    ({ major: obj3.major, minor: obj3.minor, patch: obj3.patch, prerelease: obj3.prerelease } = ReactNativeVersion);
    closure_1 = obj4;
  }
}
