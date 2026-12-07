function f10839(arg0, arg1) {
  if (arg0.state) {
    if (arg0.state.stale < false) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Cannot reduce a stale navigation state. Expo Router requires a complete state tree before handling actions, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
      throw error;
    } else {
      const state = arg0.state;
      const tmp2 = closure_1_0;
      if (typeof closure_2_1 !== "function") {
        const merged = Object.assign();
      }
      const obj = { state: null, parent: null, parentRouteIndex: null };
      obj.state = state;
      obj.parent = tmp2;
      obj.parentRouteIndex = arg1;
      closure_129_0 = obj;
      const result = closure_2_0.set(state.key, obj);
      const routes = state.routes;
      const item = routes.forEach(() => { /* body not rendered: F10839 */ });
    }
  }
}
