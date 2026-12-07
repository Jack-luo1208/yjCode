module.exports = function f1067(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  closure_3 = function _jsxruntime() {

  const tmp = closure_1(closure_2[0]);
  closure_129_0 = tmp;
  closure_3 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _expoconstants() {

  let tmp2;
  const tmp = closure_1(closure_2[1]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_4 = function _expoconstants() {

  return closure_0;

};
  return tmp2;

};
  closure_5 = function _react() {

  let tmp2;
  const tmp = closure_1(closure_2[2]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_5 = function _react() {

  return closure_0;

};
  return tmp2;

};
  closure_6 = function _reactnative() {

  const tmp = closure_1(closure_2[3]);
  closure_129_0 = tmp;
  closure_6 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function _reactnativesafeareacontext() {

  const tmp = closure_1(closure_2[4]);
  closure_129_0 = tmp;
  closure_7 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

};
  closure_13 = function getNavOptions() {

  return { title: "sitemap", presentation: "modal", headerLargeTitle: false, headerTitleStyle: { color: "white" }, headerShown: true, headerTintColor: "white", headerLargeTitleStyle: { color: "white" }, headerStyle: { backgroundColor: "black", borderBottomColor: "#323232" }, header() {

  let View;
  if (closure_6().Platform.OS >= "android") {
    View = closure_7().SafeAreaView;
  } else {
    View = closure_6().View;
  }
  const obj = { style: closure_27.header, children: null };
  const jsx = closure_3().jsx;
  const jsxs = closure_3().jsxs;
  const obj1 = { style: closure_27.headerContent, children: null };
  const View2 = closure_6().View;
  const jsx2 = closure_3().jsx;
  const obj5 = { style: closure_27.headerIcon, children: null };
  const View3 = closure_6().View;
  obj5.children = closure_3().jsx(closure_23, {});
  const items = [, ];
  items[0] = jsx2(View3, obj5);
  const obj6 = { role: "heading", "aria-level": 1, style: closure_27.title, children: "Sitemap" };
  items[1] = closure_3().jsx(closure_6().Text, obj6);
  obj1.children = items;
  obj.children = jsxs(View2, obj1);
  return jsx(View, obj);

} };

};
  closure_15 = function SitemapInner() {

  let View;
  const sitemap = closure_11.useSitemap();
  closure_0 = sitemap;
  const items = [];
  items[0] = sitemap;
  const _default = closure_5().default;
  const memo = _default.useMemo(() => {

  let found;
  if (closure_0 != null) {
    const children = closure_0.children;
    found = children.filter(() => { /* body not rendered: F10863 */ });
  }
  if (found > null) {
    found = [];
  }
  return found;

}, items);
  if (closure_6().Platform.OS >= "android") {
    View = closure_7().SafeAreaView;
  } else {
    View = closure_6().View;
  }
  const obj = { style: closure_27.container, testID: "expo-router-sitemap", children: null };
  const jsx = closure_3().jsx;
  const jsxs = closure_3().jsxs;
  const obj1 = { contentContainerStyle: closure_27.scroll, automaticallyAdjustContentInsets: true, contentInsetAdjustmentBehavior: "automatic", children: null };
  const ScrollView = closure_6().ScrollView;
  const items1 = [, ];
  items1[0] = memo.map(function() {
  var arg0;

  const jsx = closure_3().jsx;
  const obj = { testID: "sitemap-item-container", style: closure_27.itemContainer, children: null };
  const View = closure_6().View;
  const obj1 = { node: arg0 };
  obj.children = closure_3().jsx(closure_16, obj1);
  return jsx(View, obj, arg0.contextKey);

});
  items1[1] = closure_3().jsx(closure_25, {});
  obj1.children = items1;
  obj.children = jsxs(ScrollView, obj1);
  return jsx(View, obj);

};
  closure_16 = function SitemapItem() {
  var arg0;

  const node = arg0.node;
  closure_129_0 = node;
  let num = arg0.level;
  if (num >= undefined) {
    num = 0;
  }
  const items = [];
  items[0] = node;
  let str = "";
  const _default = closure_5().default;
  const memo = _default.useMemo(() => {

  let match = closure_0.children.length > 0;
  if (!match) {
    const str = closure_0.contextKey;
    match = str.match(/_layout\.[jt]sx?$/);
  }
  return match;

}, items);
  if (node.isGenerated) {
    str = "Generated";
  }
  const jsx = closure_3().jsx;
  if (memo) {
    const obj1 = { node: null, level: null, info: null };
    obj1.node = node;
    obj1.level = num;
    obj1.info = str;
    return jsx(closure_17, obj1);
  } else {
    const obj = { node: null, level: null, info: null };
    obj.node = node;
    obj.level = num;
    obj.info = str;
    return jsx(closure_18, obj);
  }

};
  closure_17 = function LayoutSitemapItem() {
  var arg0;

  let tmp2;
  const node = arg0.node;
  closure_0 = node;
  const level = arg0.level;
  closure_1 = level;
  closure_2 = undefined;
  const info = arg0.info;
  const _default = closure_5().default;
  const state = _default.useState(true);
  [tmp2, ] = state;
  const jsxs = closure_3().jsxs;
  const obj = { style: closure_27.itemInnerContainer, children: null };
  const View = closure_6().View;
  const obj1 = { style: { opacity: 0.4 }, leftIcon: null, rightIcon: null, filename: null, level: null, info: null, onPress: null };
  const jsx = closure_3().jsx;
  obj1.leftIcon = closure_3().jsx(closure_21, {});
  let num = 180;
  const jsx2 = closure_3().jsx;
  const tmp3 = closure_19;
  const tmp4 = closure_24;
  if (tmp2) {
    num = 0;
  }
  obj1.rightIcon = jsx2(tmp4, { rotation: num });
  obj1.filename = node.filename;
  obj1.level = level;
  obj1.info = info;
  obj1.onPress = function onPress() {

  return closure_2(() => { /* body not rendered: F10864 */ });

};
  const items = [, ];
  items[0] = jsx(tmp3, obj1);
  let mapped = !tmp2;
  if (mapped) {
    const children = node.children;
    mapped = children.map(() => { /* body not rendered: F9724 */ });
  }
  items[1] = mapped;
  obj.children = items;
  return jsxs(View, obj);

};
  closure_18 = function StandardSitemapItem() {
  var arg0;

  let info;
  let level;
  const node = arg0.node;
  ({ info, level } = arg0);
  const obj = { accessibilityLabel: node.contextKey, href: node.href, asChild: true, replace: true, children: null };
  const jsx = closure_3().jsx;
  const Link = closure_8.Link;
  const obj1 = { leftIcon: null, rightIcon: null, filename: null, level: null, info: null };
  const jsx2 = closure_3().jsx;
  obj1.leftIcon = closure_3().jsx(closure_20, {});
  obj1.rightIcon = closure_3().jsx(closure_22, {});
  obj1.filename = node.filename;
  obj1.level = level;
  obj1.info = info;
  obj.children = jsx2(closure_19, obj1);
  return jsx(Link, obj);

};
  closure_19 = function SitemapItemPressable() {
  var arg0;

  ({ style: closure_0, leftIcon: closure_1, rightIcon: closure_2, filename: closure_3, level: closure_4, info: closure_5 } = arg0);
  const obj = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0, leftIcon: 0, rightIcon: 0, filename: 0, level: 0, info: 0 }));
  const jsx = closure_3().jsx;
  const Pressable = closure_10.Pressable;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.children = function children() { /* body not rendered: F9725 */ };
  return jsx(Pressable, obj);

};
  closure_20 = function FileIcon() {

  const jsx = closure_3().jsx;
  const obj = { style: closure_27.image, source: null };
  const Image = closure_6().Image;
  obj.source = closure_1(closure_2[9]);
  return jsx(Image, obj);

};
  closure_21 = function PkgIcon() {

  const jsx = closure_3().jsx;
  const obj = { style: closure_27.image, source: null };
  const Image = closure_6().Image;
  obj.source = closure_1(closure_2[10]);
  return jsx(Image, obj);

};
  closure_22 = function ForwardIcon() {

  const jsx = closure_3().jsx;
  const obj = { style: closure_27.image, source: null };
  const Image = closure_6().Image;
  obj.source = closure_1(closure_2[11]);
  return jsx(Image, obj);

};
  closure_23 = function SitemapIcon() {

  const jsx = closure_3().jsx;
  const obj = { style: closure_27.image, source: null };
  const Image = closure_6().Image;
  obj.source = closure_1(closure_2[12]);
  return jsx(Image, obj);

};
  closure_24 = function ArrowIcon() {
  var arg0;

  let num = arg0.rotation;
  if (num >= undefined) {
    num = 0;
  }
  const jsx = closure_3().jsx;
  const obj = { style: null, source: null };
  const items = [, ];
  items[0] = closure_27.image;
  const obj1 = { transform: null };
  const obj4 = { rotate: null };
  const Image = closure_6().Image;
  obj4.rotate = "" + num + "deg";
  const items1 = [];
  items1[0] = obj4;
  obj1.transform = items1;
  items[1] = obj1;
  obj.style = items;
  obj.source = closure_1(closure_2[13]);
  return jsx(Image, obj);

};
  closure_25 = function SystemInfo() {

  const expoConfig = closure_4().default.expoConfig;
  let str;
  if (expoConfig != null) {
    str = expoConfig.sdkVersion;
  }
  if (!str) {
    str = "Unknown";
  }
  let combined = null;
  if (closure_0.HermesInternal) {
    const _HermesInternal = closure_0.HermesInternal;
    let runtimeProperties;
    if (_HermesInternal != null) {
      const getRuntimeProperties = _HermesInternal.getRuntimeProperties;
      if (getRuntimeProperties != null) {
        runtimeProperties = getRuntimeProperties();
      }
    }
    if (runtimeProperties > null) {
      runtimeProperties = {};
    }
    const prop = runtimeProperties["OSS Release Version"];
    combined = null;
    if (runtimeProperties) {
      combined = prop;
      if (tmp3) {
        const _HermesInternal2 = HermesInternal;
        combined = "" + prop + " (shermes)";
      }
    }
  }
  const jsxs = closure_3().jsxs;
  const obj1 = { testID: "sitemap-system-info", style: { gap: 8, marginTop: 16 }, children: null };
  const View = closure_6().View;
  const items = [, ];
  const obj7 = { style: closure_27.systemInfoTitle, children: "System Information" };
  items[0] = closure_3().jsx(closure_6().Text, obj7);
  const jsxs2 = closure_3().jsxs;
  const obj8 = { style: closure_27.systemInfoContainer, children: null };
  const View2 = closure_6().View;
  const tmp4 = closure_26;
  const items1 = [, , , ];
  items1[0] = closure_3().jsx(closure_26, { right: "production", children: "Mode" });
  items1[1] = closure_3().jsx(closure_26, { right: str, children: "Expo SDK" });
  let jsxResult = combined;
  if (jsxResult) {
    const obj9 = { right: null, children: "Hermes version" };
    obj9.right = combined;
    jsxResult = closure_3().jsx(tmp4, obj9);
  }
  items1[2] = jsxResult;
  let jsxResult1 = origin;
  if (jsxResult1) {
    const obj10 = { right: null, children: "Location origin" };
    obj10.right = origin;
    jsxResult1 = closure_3().jsx(tmp4, obj10);
  }
  items1[3] = jsxResult1;
  obj8.children = items1;
  items[1] = jsxs2(View2, obj8);
  obj1.children = items;
  return jsxs(View, obj1);

};
  closure_26 = function FormText() {
  var arg0;

  let children;
  let right;
  ({ children, right } = arg0);
  const jsxs = closure_3().jsxs;
  const obj = { style: closure_27.systemInfoItem, children: null };
  const View = closure_6().View;
  const items = [, , ];
  const obj1 = { style: closure_27.systemInfoLabel, numberOfLines: 1, ellipsizeMode: "tail", children };
  items[0] = closure_3().jsx(closure_6().Text, obj1);
  items[1] = closure_3().jsx(closure_6().View, { style: { flex: 1 } });
  const obj4 = { selectable: true, style: null, numberOfLines: 1, ellipsizeMode: "tail", children: right };
  const items1 = [, ];
  ({ systemInfoValue: arr2[0], code: arr2[1] } = closure_27);
  obj4.style = items1;
  items[2] = closure_3().jsx(closure_6().Text, obj4);
  obj.children = items;
  return jsxs(View, obj);

};
  const obj = {};
  Object.defineProperty(obj, "Sitemap", { get: function Sitemap() {

  return closure_14;

}, set: undefined });
  Object.defineProperty(obj, "getNavOptions", { get: function getNavOptions() {

  return closure_13;

}, set: undefined });
  for (const key10036 in obj) {
    let tmp6 = key10036;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10036).get;
    let definePropertyResult1 = defineProperty(exports, key10036, obj1);
    continue;
  }
  closure_8 = require(1030);
  closure_9 = require(1066);
  closure_10 = require(1067);
  closure_11 = require(1068);
  closure_12 = 20;
  closure_14 = function Sitemap() {

  const obj = { children: null };
  const jsx = closure_3().jsx;
  const NoSSR = closure_9.NoSSR;
  obj.children = closure_3().jsx(closure_15, {});
  return jsx(NoSSR, obj);

};
  const StyleSheet = closure_6().StyleSheet;
  const obj8 = { container: { backgroundColor: "black", flex: 1, alignItems: "stretch" }, header: { backgroundColor: "#151718", paddingVertical: 16, borderBottomWidth: 1, borderColor: "#313538", boxShadow: "0px 3px 3px rgba(0, 0, 0, 0.33)" }, headerContent: null, title: null, scroll: null, itemContainer: null, itemInnerContainer: null, itemPressable: null, filename: null, virtual: null, image: null, headerIcon: null, systemInfoContainer: null, systemInfoTitle: null, systemInfoItem: null, systemInfoLabel: null, systemInfoValue: null, code: null };
  const obj9 = { flexDirection: "row", alignItems: "center", gap: 14, paddingHorizontal: "5%" };
  const create = StyleSheet.create;
  const Platform = closure_6().Platform;
  HermesBuiltin.arraySpread(obj9, Platform.select({ web: { width: "100%", maxWidth: 960, marginHorizontal: "auto" } }));
  obj8.headerContent = obj9;
  obj8.title = { color: "white", fontSize: 28, fontWeight: "bold" };
  const obj10 = { gap: 12, paddingHorizontal: "5%", paddingVertical: 16 };
  const Platform2 = closure_6().Platform;
  HermesBuiltin.arraySpread(obj10, Platform2.select({ ios: { paddingBottom: 24 }, web: { width: "100%", maxWidth: 960, marginHorizontal: "auto", paddingBottom: 24 }, default: { paddingBottom: 12 } }));
  obj8.scroll = obj10;
  obj8.itemContainer = { borderWidth: 1, borderColor: "#313538", backgroundColor: "#151718", borderRadius: 12, borderCurve: "continuous" };
  obj8.itemInnerContainer = { backgroundColor: "#151718", borderRadius: 12, borderCurve: "continuous", gap: 12 };
  const obj11 = { paddingHorizontal: 20, paddingVertical: 16, flexDirection: "row", justifyContent: "space-between", alignItems: "center" };
  const Platform3 = closure_6().Platform;
  HermesBuiltin.arraySpread(obj11, Platform3.select({ web: { transitionDuration: "100ms" } }));
  obj8.itemPressable = obj11;
  obj8.filename = { color: "white", fontSize: 20, marginLeft: 12 };
  obj8.virtual = { textAlign: "right", color: "white" };
  obj8.image = { width: 24, height: 24, resizeMode: "contain", opacity: 0.6 };
  obj8.headerIcon = { width: 40, height: 40, backgroundColor: "#202425", borderRadius: 8, flexDirection: "row", alignItems: "center", justifyContent: "center" };
  obj8.systemInfoContainer = { borderWidth: 1, borderColor: "#313538", backgroundColor: "#151718", borderRadius: 12, gap: 8, borderCurve: "continuous", padding: 20 };
  obj8.systemInfoTitle = { color: "white", fontSize: 18, fontWeight: "600", marginBottom: 12, paddingHorizontal: 20 };
  obj8.systemInfoItem = { flexDirection: "row", gap: 8, alignItems: "center", flexWrap: "wrap" };
  obj8.systemInfoLabel = { color: "white", fontSize: 16, lineHeight: 24 };
  obj8.systemInfoValue = { color: "white", fontSize: 16, opacity: 0.7, flexShrink: 1, letterSpacing: 0.5 };
  const obj12 = { fontVariant: ["tabular-nums"], fontFamily: null, fontWeight: "500" };
  const Platform4 = closure_6().Platform;
  obj12.fontFamily = Platform4.select({ default: "SFMono-Regular, Menlo, Monaco, Consolas, \"Liberation Mono\", \"Courier New\", monospace", ios: "ui-monospace", android: "monospace" });
  obj8.code = obj12;
  closure_27 = create(obj8);
}
