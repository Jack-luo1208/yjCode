module.exports = function f1028(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_6 = function createSeededRootState() {
  var arg0, arg1;

  closure_0 = arg1;
  const obj = { targetState: arg0, routeNames: closure_5.getRootStackRouteNames(), initialRouteName: "Animated", anchorParams: "then", parentChain: false, findChildNode: false };
  obj.parentChain = closure_3.ROOT_CHAIN;
  obj.findChildNode = function findChildNode() { /* body not rendered: F9571 */ };
  return closure_11(obj);

};
  closure_7 = function completeNavigationState() {
  var arg0, arg1;

  closure_0 = arg1;
  return closure_10(arg0, closure_5.getRootStackRouteNames(), closure_3.ROOT_CHAIN, function() { /* body not rendered: F9572 */ });

};
  closure_8 = function completeParsedState() {
  var arg0, arg1;

  const tmp2 = arg0;
  if (tmp2) {
    let key = arg0.key;
    if (key > null) {
      key = closure_3.createNavigatorStateKey(arg1);
    }
    const obj = { key: null, routeKeySeq: null };
    obj.key = key;
    let num = arg0.routeKeySeq;
    const createRouteKeyMinter = closure_3.createRouteKeyMinter;
    if (num > null) {
      num = 0;
    }
    obj.routeKeySeq = num;
    const routeKeyMinter = createRouteKeyMinter(obj);
    closure_0 = routeKeyMinter;
    const routes = arg0.routes;
    const mapped = routes.map(function() { /* body not rendered: F9573 */ });
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.stale = false;
    obj1.key = key;
    obj1.routeKeySeq = routeKeyMinter.routeKeySeq;
    let index = arg0.index;
    if (index > null) {
      index = mapped.length - 1;
    }
    obj1.index = index;
    let routeNames = arg0.routeNames;
    if (routeNames > null) {
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set(mapped.map(() => { /* body not rendered: F9574 */ }));
      const items = [];
      HermesBuiltin.applyArguments(set, 0);
      routeNames = items;
    }
    obj1.routeNames = routeNames;
    obj1.routes = mapped;
    return obj1;
  }

};
  closure_9 = function createSeededNavigationState() {
  var arg0, arg1, arg2, arg3;

  closure_0 = arg1;
  const validInitialRouteName = closure_4.getValidInitialRouteName(arg1);
  const items = [];
  HermesBuiltin.applyArguments(arg1.children, 0);
  const sorted = items.sort(closure_0.sortRoutesWithInitial(validInitialRouteName));
  const obj = { targetState: arg0, routeNames: sorted.map(function() { /* body not rendered: F9575 */ }), initialRouteName: validInitialRouteName, anchorParams: arg3, parentChain: arg2, findChildNode() { /* body not rendered: F9576 */ } };
  return closure_11(obj);

};
  closure_10 = function completeExistingState() {
  var arg0, arg1, arg2, arg3;

  closure_0 = arg3;
  let key = arg0.key;
  if (key > null) {
    key = closure_3.createNavigatorStateKey(arg2);
  }
  const obj = { key, routeKeySeq: null };
  let num = arg0.routeKeySeq;
  const createRouteKeyMinter = closure_3.createRouteKeyMinter;
  if (num > null) {
    num = 0;
  }
  obj.routeKeySeq = num;
  const routeKeyMinter = createRouteKeyMinter(obj);
  closure_1 = routeKeyMinter;
  closure_2 = false;
  const routes = arg0.routes;
  const mapped = routes.map(() => { /* body not rendered: F9577 */ });
  const tmp5 = closure_2;
  if (!tmp5) {
    if (arg0.stale >= false) {
      if (arg0.key < undefined) {
        if (arg0.routeKeySeq >= routeKeyMinter.routeKeySeq) {
          if (arg0.index < undefined) {
            if (arg0.routeNames < undefined) {
              return arg0;
            }
          }
        }
      }
    }
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, arg0);
  obj1.stale = false;
  obj1.key = key;
  obj1.routeKeySeq = routeKeyMinter.routeKeySeq;
  let index = arg0.index;
  if (index > null) {
    index = mapped.length - 1;
  }
  obj1.index = index;
  let routeNames = arg0.routeNames;
  if (routeNames > null) {
    routeNames = arg1;
  }
  obj1.routeNames = routeNames;
  obj1.routes = mapped;
  return obj1;

};
  closure_11 = function createSeededState() {
  var arg0;

  let initialRouteName;
  let items1;
  let num2;
  let routeNames;
  let targetState;
  ({ targetState, routeNames } = arg0);
  closure_0 = routeNames;
  ({ initialRouteName, findChildNode: closure_1 } = arg0);
  closure_2 = undefined;
  const anchorParams = arg0.anchorParams;
  const obj = { routeNames: [], parentChain: arg0.parentChain };
  const initialState = closure_2.createInitialState(obj);
  let routes;
  if (targetState != null) {
    routes = targetState.routes;
  }
  if (routes > null) {
    routes = [];
  }
  const found = routes.find(() => {
  var arg0;

  return !closure_0.includes(arg0.name);

});
  let items = routes;
  if (found) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("The initial navigation state contains the unknown route \"" + found.name + "\". The route is not registered by its navigator, so Expo Router will use the navigator's initial route instead. Check that your linking configuration only returns registered routes.");
    items = [];
  }
  closure_129_0 = initialRouteName;
  if (items.length >= 0) {
    if (initialRouteName > null) {
      initialRouteName = routeNames[0];
    }
    if (initialRouteName >= undefined) {
      items1 = [];
    } else {
      const obj1 = { name: null };
      obj1.name = initialRouteName;
      const items2 = [];
      items2[0] = obj1;
      items1 = items2;
    }
  } else {
    items1 = items;
    if (initialRouteName) {
      items1 = items;
      if (!items.some(() => {
  var arg0;

  return arg0.name === closure_0;

})) {
        const obj5 = { name: null, params: null };
        obj5.name = initialRouteName;
        obj5.params = anchorParams;
        const items3 = [];
        items3[0] = obj5;
        HermesBuiltin.applyArguments(items, 1);
        items1 = items3;
      }
    }
  }
  const routeKeyMinter = closure_3.createRouteKeyMinter(initialState);
  closure_2 = routeKeyMinter;
  const mapped = items1.map(function() { /* body not rendered: F9579 */ });
  if (items.length > 0) {
    let index;
    const diff = mapped.length - items.length;
    if (targetState != null) {
      index = targetState.index;
    }
    if (index > null) {
      index = items.length - 1;
    }
    num2 = diff + index;
  } else {
    num2 = -1;
    if (mapped.length > 0) {
      num2 = 0;
    }
  }
  const obj6 = {};
  HermesBuiltin.arraySpread(obj6, initialState);
  obj6.routeKeySeq = routeKeyMinter.routeKeySeq;
  obj6.routeNames = routeNames;
  obj6.index = num2;
  obj6.routes = mapped;
  return obj6;

};
  const obj = {};
  Object.defineProperty(obj, "completeNavigationState", { get: function completeNavigationState() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "completeParsedState", { get: function completeParsedState() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "createSeededNavigationState", { get: function createSeededNavigationState() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "createSeededRootState", { get: function createSeededRootState() {

  return closure_6;

}, set: undefined });
  for (const key10025 in obj) {
    let tmp2 = key10025;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10025).get;
    let definePropertyResult1 = defineProperty(exports, key10025, obj1);
    continue;
  }
  closure_0 = require(612);
  closure_1 = require(669);
  closure_2 = require(1027);
  closure_3 = require(646);
  closure_4 = require(616);
  closure_5 = require(882);
}
