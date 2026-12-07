function useSortedScreens(arg0) {
  let items3;
  let map = arg1;
  if (arg1 >= undefined) {
    const _Map = Map;
    const self = this;
    const self2 = this;
    map = new Map();
  }
  closure_0 = map;
  closure_1 = undefined;
  const obj = closure_4;
  const routeNode = closure_4.useRouteNode();
  let children;
  if (routeNode != null) {
    children = routeNode.children;
  }
  if (children > null) {
    children = [];
  }
  if (children.length) {
    let mapped1;
    let items = arg0;
    const validInitialRouteName = closure_18.getValidInitialRouteName(routeNode);
    closure_129_0 = children;
    if (arg0 >= undefined) {
      items = [];
    }
    closure_129_1 = undefined;
    let length;
    if (items != null) {
      length = items.length;
    }
    if (length) {
      const items1 = [];
      HermesBuiltin.applyArguments(children, 0);
      closure_129_1 = items1;
      const mapped = items.map(function() { /* body not rendered: F9255 */ });
      const _Boolean = Boolean;
      const found = mapped.filter(Boolean);
      const push = found.push;
      const sorted = items1.sort(obj.sortRoutesWithInitial(validInitialRouteName));
      const items2 = [];
      HermesBuiltin.applyArguments(sorted.map(function() { /* body not rendered: F9256 */ }), 0);
      HermesBuiltin.applyWithNewTarget(items2, found);
      mapped1 = found;
    } else {
      const sorted1 = children.sort(obj.sortRoutesWithInitial(validInitialRouteName));
      mapped1 = sorted1.map(() => { /* body not rendered: F9254 */ });
    }
    items3 = mapped1;
  } else {
    items3 = [];
  }
  closure_1 = items3;
  const items4 = [, ];
  items4[0] = items3;
  items4[1] = map;
  const _default = closure_3().default;
  return _default.useMemo(() => { /* body not rendered: F9257 */ }, items4);
}
