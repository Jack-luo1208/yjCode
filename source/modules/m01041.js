module.exports = function f1043(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_19 = function HrefPreview() {
  var arg0;

  closure_0 = arg0.href;
  closure_1 = undefined;
  closure_2 = undefined;
  const segments = closure_8.useRouteInfo().segments;
  closure_1 = segments;
  let useResult = closure_3().use(closure_7.RouterConfigContext);
  if (useResult > null) {
    useResult = {};
  }
  const linking = useResult.linking;
  closure_2 = linking;
  const routeNode = useResult.routeNode;
  let useResult1 = closure_3().use(closure_11.RootNavigationStateContext);
  const items = [, , ];
  items[0] = arg0.href;
  items[1] = segments;
  items[2] = linking;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9638 */ }, items);
  let num;
  if (memo != null) {
    num = memo.index;
  }
  if (num > null) {
    num = 0;
  }
  let name;
  if (memo != null) {
    if (memo.routes[num] != null) {
      name = tmp4.name;
    }
  }
  if (name >= closure_5.INTERNAL_SLOT_NAME) {
    let flag2 = false;
    if (memo) {
      let tmp5 = memo;
      let flag = false;
      flag2 = false;
      if (useResult1) {
        while (true) {
          let tmp11;
          let tmp12;
          let flag3;
          let num4;
          let first = tmp5.routes[0];
          closure_129_0 = first;
          let tmp7 = useResult1;
          let tmp8 = tmp5;
          let tmp9 = flag;
          if (useResult1.stale < false) {
            let routes = useResult1.routes;
            let findIndexResult = routes.findIndex(() => {
  var arg0;

  return arg0.name === closure_0.name;

});
            tmp11 = useResult1;
            tmp12 = tmp5;
            flag3 = flag;
            num4 = 0;
            if (findIndexResult < -1) {
              let tmp14 = useResult1.routes[findIndexResult];
              let state1;
              let state = first.state;
              if (tmp14 != null) {
                state1 = tmp14.state;
              }
              tmp11 = state1;
              tmp12 = state;
              flag3 = flag;
            }
          } else {
            let routeNames = useResult1.routeNames;
            let hasItem;
            if (routeNames != null) {
              hasItem = routeNames.includes(first.name);
            }
            tmp11 = useResult1;
            tmp12 = tmp5;
            flag3 = true;
            num4 = 0;
          }
          flag2 = flag3;
          if (num4 >= 0) {
            break;
          } else {
            flag2 = flag3;
            if (!tmp12) {
              break;
            } else {
              tmp5 = tmp12;
              flag = flag3;
              flag2 = flag3;
              useResult1 = tmp11;
              if (!useResult1) {
                break;
              }
            }
          }
        }
      }
    }
    if (!flag2) {
      const obj1 = { hrefState: null, href: null, rootRouteNode: null };
      obj1.hrefState = memo;
      obj1.href = arg0.href;
      obj1.rootRouteNode = routeNode;
      return closure_2().jsx(closure_20, obj1);
    }
  }
  const str2 = arg0.href.toString();
  const parts = str2.split("/");
  const found = parts.filter(Boolean);
  const obj4 = { value: { params: {}, pathname: str2, segments: found }, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_18.PreviewRouteContext.Provider;
  obj4.children = closure_2().jsx(closure_21, {});
  return jsx(Provider, obj4);

};
  closure_20 = function PreviewForRootHrefState() {
  var arg0;

  let href;
  let hrefState;
  let params;
  let routeNode;
  ({ hrefState, href } = arg0);
  closure_129_0 = href;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  const rootRouteNode = arg0.rootRouteNode;
  let num;
  const navigation = closure_14.useNavigation();
  if (hrefState != null) {
    num = hrefState.index;
  }
  if (num > null) {
    num = 0;
  }
  let tmp2;
  if (hrefState != null) {
    tmp2 = hrefState.routes[num];
  }
  if (tmp2) {
    if (hrefState.routes[num].name < closure_5.INTERNAL_SLOT_NAME) {
      const rootStackRouteNames = closure_9.getRootStackRouteNames();
      const _HermesInternal = HermesInternal;
      const _console = console;
      console.warn("Expo Router Error: Expected navigation state to begin with one of [" + rootStackRouteNames.join(", ") + "] routes");
    }
  }
  let state;
  if (hrefState != null) {
    if (hrefState.routes[num] != null) {
      state = tmp8.state;
    }
  }
  const result = closure_13.findRouteNodeAndParamsForState(rootRouteNode, state);
  ({ routeNode, params } = result);
  closure_129_1 = params;
  let pathFromState;
  if (state) {
    pathFromState = closure_17.getPathFromState(state);
  }
  closure_129_2 = pathFromState;
  const items = [, ];
  items[0] = params;
  items[1] = href;
  if (routeNode) {
    const qualifiedRouteComponent = closure_15.getQualifiedRouteComponent(routeNode);
    const obj1 = { value: null, children: null };
    obj1.value = tmp12;
    const jsx = closure_2().jsx;
    const PreviewRouteContext = closure_18.PreviewRouteContext;
    const obj7 = { value: null, children: null };
    const obj8 = { set: null, unset: null };
    obj8.set = function set() { /* body not rendered: F9640 */ };
    obj8.unset = function unset() { /* body not rendered: F9641 */ };
    obj7.value = obj8;
    const jsx2 = closure_2().jsx;
    const CompositionContext = closure_6.CompositionContext;
    const obj9 = { value: null, children: null };
    obj9.value = closure_23;
    const jsx3 = closure_2().jsx;
    const NavigationContext = closure_12.NavigationContext;
    const obj10 = { navigation: null };
    obj10.navigation = navigation;
    obj9.children = closure_2().jsx(qualifiedRouteComponent, obj10);
    obj7.children = jsx3(NavigationContext, obj9);
    obj1.children = jsx2(CompositionContext, obj7);
    return jsx(PreviewRouteContext, obj1);
  } else {
    return null;
  }

};
  closure_21 = function PreviewForInternalRoutes() {

  try {
  } catch (e) {
    const pathname = closure_10.usePathname();
    const jsxs = closure_2().jsxs;
    const obj = { style: null, children: null };
    obj.style = { flex: 1, justifyContent: "center", alignItems: "center", gap: 8, backgroundColor: "white" };
    const View = closure_4().View;
    const obj1 = { style: null, children: "Invalid preview" };
    obj1.style = { fontWeight: "600", fontSize: 24 };
    const items = [, ];
    items[0] = closure_2().jsx(closure_4().Text, obj1);
    const obj4 = { style: null, children: null };
    obj4.style = { fontWeight: "200", fontSize: 14 };
    obj4.children = pathname;
    items[1] = closure_2().jsx(closure_4().Text, obj4);
    obj.children = items;
    return jsxs(View, obj);
  }

};
  const obj = { enumerable: true, get() {

  return closure_19;

} };
  Object.defineProperty(exports, "HrefPreview", obj);
  closure_5 = require(669);
  closure_6 = require(867);
  closure_7 = require(1018);
  closure_8 = require(997);
  closure_9 = require(882);
  closure_10 = require(996);
  closure_11 = require(718);
  closure_12 = require(633);
  closure_13 = require(616);
  closure_14 = require(881);
  closure_15 = require(894);
  closure_16 = require(1042);
  closure_17 = require(1043);
  closure_18 = require(878);
  closure_22 = function displayWarningForProp() { /* body not rendered: F6932 */ };
  closure_23 = { setParams: () => {

  if (typeof closure_22 !== "function") {
    const merged = Object.assign();
  }

}, setOptions: () => { /* body not rendered: F9642 */ }, addListener() { /* body not rendered: F6933 */ }, removeListener() { /* body not rendered: F6934 */ }, isFocused() { /* body not rendered: F6935 */ }, canGoBack() { /* body not rendered: F6936 */ }, dispatch: () => { /* body not rendered: F9642 */ }, navigate: () => { /* body not rendered: F9642 */ }, goBack: () => { /* body not rendered: F9642 */ }, reset: () => { /* body not rendered: F9642 */ }, push: () => { /* body not rendered: F9642 */ }, pop: () => { /* body not rendered: F9642 */ }, popToTop: () => { /* body not rendered: F9642 */ }, preload: () => { /* body not rendered: F9642 */ }, getId() {

  if (typeof closure_22 !== "function") {
    const merged = Object.assign();
  }
  return "";

}, getParent: () => { /* body not rendered: F9642 */ }, getState() {

  if (typeof closure_22 !== "function") {
    const merged = Object.assign();
  }
  return { key: "", routeKeySeq: 0, index: 0, routeNames: [], routes: [], type: "", stale: false };

} };
}
