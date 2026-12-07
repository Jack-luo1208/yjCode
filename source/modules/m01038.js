module.exports = function f1040(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_16(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_3 = function _react() {

  return closure_0;

};
  return value;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_16 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_16 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_18 = function LinkWithPreview() {
  var arg0;

  let tmp3;
  let tmp7;
  const children = arg0.children;
  closure_0 = children;
  const str = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0 }));
  closure_1 = str;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  closure_10 = undefined;
  closure_11 = undefined;
  closure_12 = undefined;
  closure_13 = undefined;
  closure_14 = undefined;
  closure_15 = undefined;
  closure_2 = closure_5.useRouter();
  closure_3 = closure_13.useLinkPreviewContext().setOpenPreviewKey;
  const state = closure_3().useState(false);
  [tmp3, ] = state;
  const str2 = closure_12.resolveHref(str.hrefForPreviewNavigation);
  const first = str2.split("?")[0];
  closure_6 = first;
  closure_7 = closure_3().useRef(first);
  const items = [];
  items[0] = first;
  const effect = closure_3().useEffect(function() {

  const tmp = closure_7;
  if (closure_4) {
    if (tmp.current < closure_6) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Link does not support changing the href prop after the preview has been opened. Please ensure that the href prop is stable and does not change between renders.");
      throw error;
    }
  } else {
    tmp.current = closure_6;
  }

}, items);
  const previewActivationPath = closure_15.usePreviewActivationPath();
  [tmp7, , ] = previewActivationPath;
  const items1 = [, ];
  ({ href: arr2[0], replace: arr2[1] } = str);
  const effect1 = closure_3().useEffect(() => {

  if (closure_1.replace) {
    const _console = console;
    console.warn("Using replace links with preview is not supported");
  }

}, items1);
  const items2 = [];
  items2[0] = children;
  const _default = closure_3().default;
  const memo = _default.useMemo(() => { /* body not rendered: F9621 */ }, items2);
  closure_11 = memo;
  const items3 = [];
  items3[0] = children;
  const _default2 = closure_3().default;
  const memo1 = _default2.useMemo(function() { /* body not rendered: F9622 */ }, items3);
  const items4 = [];
  items4[0] = children;
  const _default3 = closure_3().default;
  const memo2 = _default3.useMemo(function() { /* body not rendered: F9623 */ }, items4);
  closure_12 = memo2;
  if (memo2) {
    if (!memo) {
      const _console = console;
      console.warn("When you use Link.Preview, you must use Link.Trigger to specify the trigger element.");
    }
  }
  const items5 = [, ];
  items5[0] = memo;
  items5[1] = children;
  const _default4 = closure_3().default;
  const memo3 = _default4.useMemo(function() { /* body not rendered: F9624 */ }, items5);
  const items6 = [, ];
  items6[0] = memo2;
  items6[1] = str.href;
  const _default5 = closure_3().default;
  const memo4 = _default5.useMemo(function() { /* body not rendered: F9625 */ }, items6);
  closure_13 = closure_3().useRef(false);
  closure_14 = closure_3().useRef(undefined);
  const items7 = [];
  items7[0] = tmp7;
  closure_15 = memo2;
  const memo5 = closure_3().useMemo(function() {

  let tmp2;
  if (closure_8) {
    const obj = { path: null };
    obj.path = tmp;
    tmp2 = obj;
  }
  return tmp2;

}, items7);
  const replace = str.replace;
  const jsx = closure_2().jsx;
  if (replace) {
    const obj1 = { children: null };
    obj1.children = children;
    const BaseExpoRouterLink2 = closure_8.BaseExpoRouterLink;
    HermesBuiltin.arraySpread(obj1, str);
    return jsx(BaseExpoRouterLink2, obj1);
  } else {
    const obj = { previewActivationPath: null, onWillPreviewOpen: null, onPreviewWillClose: null, onPreviewDidClose: null, onPreviewTapped: null, style: null, disableForceFlatten: true, children: null };
    obj.previewActivationPath = memo5;
    obj.onWillPreviewOpen = function onWillPreviewOpen() {

  const tmp = closure_15;
  if (tmp) {
    closure_13.current = false;
    closure_14.current = undefined;
    closure_9(closure_1.href);
    closure_5(true);
  }

};
    obj.onPreviewWillClose = function onPreviewWillClose() { /* body not rendered: F9628 */ };
    obj.onPreviewDidClose = function onPreviewDidClose() { /* body not rendered: F9629 */ };
    obj.onPreviewTapped = function onPreviewTapped() { /* body not rendered: F9630 */ };
    obj.style = { display: "contents" };
    const NativeLinkPreview = closure_14.NativeLinkPreview;
    const obj7 = { value: true, children: null };
    const jsx2 = closure_2().jsx;
    const NativeMenuContext = closure_10.NativeMenuContext;
    const obj8 = { value: null, children: null };
    const obj9 = { isVisible: null, href: null };
    obj9.isVisible = tmp3;
    obj9.href = str.hrefForPreviewNavigation;
    obj8.value = obj9;
    const jsxs = closure_2().jsxs;
    const InternalLinkPreviewContext = closure_9.InternalLinkPreviewContext;
    const obj10 = {};
    const jsx3 = closure_2().jsx;
    const BaseExpoRouterLink = closure_8.BaseExpoRouterLink;
    HermesBuiltin.arraySpread(obj10, str);
    obj10.children = memo3;
    obj10.ref = str.ref;
    const items8 = [, , ];
    items8[0] = jsx3(BaseExpoRouterLink, obj10);
    items8[1] = memo4;
    items8[2] = memo1;
    obj8.children = items8;
    obj7.children = jsxs(InternalLinkPreviewContext, obj8);
    obj.children = jsx2(NativeMenuContext, obj7);
    return jsx(NativeLinkPreview, obj);
  }

};
  const obj = { enumerable: true, get() {

  return closure_18;

} };
  Object.defineProperty(exports, "LinkWithPreview", obj);
  closure_5 = require(996);
  closure_6 = require(883);
  closure_7 = require(672);
  closure_8 = require(1032);
  closure_9 = require(1039);
  closure_10 = require(976);
  closure_11 = require(1040);
  closure_12 = require(706);
  closure_13 = require(873);
  closure_14 = require(1046);
  closure_15 = require(1049);
  let isPad = closure_4().Platform.OS === "ios";
  if (isPad) {
    isPad = closure_4().Platform.isPad;
  }
  closure_17 = isPad;
}
