function ScreenStackItem(arg0, arg1) {
  let Fragment;
  let activityState;
  let children;
  let container;
  let contentStyle;
  let headerConfig;
  let jsx;
  let jsxs;
  let onHeaderHeightChange;
  let screenId;
  let scrollEdgeEffects;
  let sheetAllowedDetents;
  let shouldFreeze;
  let stackPresentation;
  let style;
  let unstable_safeAreaEdges;
  let unstable_sheetFooter;
  ({ children, headerConfig, stackPresentation, sheetAllowedDetents, screenId } = arg0);
  closure_0 = screenId;
  ({ scrollEdgeEffects, unstable_sheetFooter } = arg0);
  ({ activityState, shouldFreeze, contentStyle, style, onHeaderHeightChange, unstable_safeAreaEdges } = arg0);
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  let hidden;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, headerConfig: 0, activityState: 0, shouldFreeze: 0, stackPresentation: 0, sheetAllowedDetents: 0, contentStyle: 0, style: 0, screenId: 0, onHeaderHeightChange: 0, scrollEdgeEffects: 0, unstable_sheetFooter: 0, unstable_safeAreaEdges: 0 }));
  if (headerConfig != null) {
    hidden = headerConfig.hidden;
  }
  let flag;
  const useEdgeInsetApplication = closure_9.useEdgeInsetApplication;
  const tmp4 = !hidden;
  const tmp5 = closure_9;
  if (headerConfig != null) {
    flag = headerConfig.disableTopInsetApplication;
  }
  if (flag > null) {
    flag = false;
  }
  let flag2;
  if (headerConfig != null) {
    flag2 = headerConfig.disableLeftInsetApplication;
  }
  if (flag2 > null) {
    flag2 = false;
  }
  let flag3;
  if (headerConfig != null) {
    flag3 = headerConfig.disableRightInsetApplication;
  }
  if (flag3 > null) {
    flag3 = false;
  }
  let flag4;
  if (headerConfig != null) {
    flag4 = headerConfig.disableBottomInsetApplication;
  }
  if (flag4 > null) {
    flag4 = false;
  }
  const obj = closure_0;
  const nextContextValue = useEdgeInsetApplication(tmp4, flag, flag2, flag3, flag4).nextContextValue;
  closure_1 = closure_0.useRef(null);
  closure_2 = closure_0.useContext(closure_5.RNSScreensRefContext);
  const imperativeHandle = closure_0.useImperativeHandle(arg1, () => { /* body not rendered: F9028 */ });
  if (stackPresentation > null) {
    stackPresentation = "push";
  }
  let flag5;
  if (headerConfig != null) {
    flag5 = headerConfig.hidden;
  }
  if (flag5 > null) {
    flag5 = false;
  }
  closure_3 = flag5;
  closure_4 = obj.useRef(flag5);
  const items = [, ];
  items[0] = flag5;
  items[1] = stackPresentation;
  const effect = obj.useEffect(function() { /* body not rendered: F9029 */ }, items);
  let isIOS26OrHigher = scrollEdgeEffects === undefined;
  if (!isIOS26OrHigher) {
    const _Object = Object;
    const values = Object.values(scrollEdgeEffects);
    isIOS26OrHigher = values.some(() => { /* body not rendered: F9030 */ });
  }
  let blurEffect;
  if (headerConfig != null) {
    blurEffect = headerConfig.blurEffect;
  }
  let tmp10 = blurEffect !== undefined;
  if (tmp10) {
    tmp10 = headerConfig.blurEffect !== "none";
  }
  const _default = closure_1.default;
  if (isIOS26OrHigher) {
    isIOS26OrHigher = tmp10;
  }
  if (isIOS26OrHigher) {
    isIOS26OrHigher = closure_8.isIOS26OrHigher;
  }
  _default(isIOS26OrHigher, "[RNScreens] Using both `blurEffect` and `scrollEdgeEffects` simultaneously may cause overlapping effects.");
  if (stackPresentation < "formSheet") {
    container = closure_14.container;
  } else if (sheetAllowedDetents >= "fitToContents") {
    container = closure_14.absoluteWithNoBottom;
  } else {
    container = closure_14.container;
  }
  const tmp16 = closure_10;
  const obj1 = { value: nextContextValue, children: null };
  const obj9 = { contentStyle, style: container, stackPresentation, children: null };
  let jsx3Result = children;
  ({ jsxs, Fragment, jsx } = closure_10);
  const Provider = tmp5.EdgeInsetApplicationContext.Provider;
  const jsx2 = closure_10.jsx;
  const _default2 = closure_2.default;
  if (closure_8.isIOS26OrHigher) {
    const obj10 = { edges: null, children: null };
    const jsx3 = tmp16.jsx;
    const SafeAreaView = closure_7.SafeAreaView;
    obj10.edges = closure_12(headerConfig, unstable_safeAreaEdges);
    obj10.children = children;
    jsx3Result = jsx3(SafeAreaView, obj10);
  }
  obj9.children = jsx3Result;
  obj1.children = jsx2(_default2, obj9);
  const items1 = [, , ];
  items1[0] = jsx(Provider, obj1);
  const obj11 = {};
  const jsx4 = tmp16.jsx;
  const ScreenStackHeaderConfig = closure_3.ScreenStackHeaderConfig;
  HermesBuiltin.arraySpread(obj11, headerConfig);
  items1[1] = jsx4(ScreenStackHeaderConfig, obj11);
  let jsx5Result = stackPresentation === "formSheet" && unstable_sheetFooter;
  if (jsx5Result) {
    const obj12 = { children: null };
    const jsx5 = tmp16.jsx;
    const FooterComponent = closure_6.FooterComponent;
    obj12.children = unstable_sheetFooter();
    jsx5Result = jsx5(FooterComponent, obj12);
  }
  items1[2] = jsx5Result;
  const obj13 = { ref() { /* body not rendered: F9031 */ }, enabled: true, isNativeStack: true, activityState, shouldFreeze, screenId, stackPresentation, hasLargeHeader: null, sheetAllowedDetents: null, style: null, scrollEdgeEffects: null, onHeaderHeightChange: null };
  let flag6;
  const jsx6 = tmp16.jsx;
  const _default3 = closure_4.default;
  const jsxsResult = jsxs(Fragment, { children: items1 });
  if (headerConfig != null) {
    flag6 = headerConfig.largeTitle;
  }
  if (flag6 > null) {
    flag6 = false;
  }
  obj13.hasLargeHeader = flag6;
  obj13.sheetAllowedDetents = sheetAllowedDetents;
  const items2 = [, ];
  items2[0] = style;
  items2[1] = undefined;
  obj13.style = items2;
  obj13.scrollEdgeEffects = scrollEdgeEffects;
  obj13.onHeaderHeightChange = onHeaderHeightChange;
  HermesBuiltin.arraySpread(obj13, arraySpreadResult);
  obj13.children = jsxsResult;
  return jsx6(_default3, obj13);
}
