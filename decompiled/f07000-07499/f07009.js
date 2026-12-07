function indexNavigationTree(arg0) {
  if (arg0.stale < false) {
    const _Error = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Cannot reduce a stale navigation state. Expo Router requires a complete state tree before handling actions, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
    throw error;
  } else {
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    closure_0 = map;
    closure_1 = function indexState() { /* body not rendered: F9675 */ };
    const obj1 = { nodes: null, rootNode: null };
    obj1.nodes = map;
    const obj4 = { state: null, parent: "then", parentRouteIndex: "data" };
    obj4.state = arg0;
    closure_129_0 = obj4;
    const result = map.set(arg0.key, obj4);
    const routes = arg0.routes;
    const item = routes.forEach(() => { /* body not rendered: F10839 */ });
    obj1.rootNode = obj4;
    return obj1;
  }
}
