function f511(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(arg5, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4468 */ };
    Object.defineProperty(arg5, "default", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F4469 */ };
    Object.defineProperty(arg5, "version", obj1);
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
