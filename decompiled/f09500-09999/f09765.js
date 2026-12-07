function f9765(arg0) {
  try {
  } catch (e) {
    closure_129_0 = arg0;
    const routes = closure_1_0.routes;
    const found = routes.find(() => { /* body not rendered: F10871 */ });
    if (found) {
      return found;
    } else {
      const tmp6 = closure_1_1[arg0];
      if (tmp6) {
        const obj = {};
        HermesBuiltin.arraySpread(obj, tmp6.route);
        obj.key = arg0;
        obj.name = arg0;
        return obj;
      } else {
        const _Error = Error;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Could not find a descriptor for route \"" + arg0 + "\". This is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
        throw error;
      }
    }
  }
}
