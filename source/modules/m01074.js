module.exports = function f1076(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _expolinking() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _expolinking() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _react() {

  let tmp2;
  const tmp = closure_0(closure_1[2]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_4 = function _react() {

  return closure_0;

};
  return tmp2;

};
  closure_5 = function _reactnative() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_12 = function Unmatched() {

  const obj = { children: null };
  const jsx = closure_2().jsx;
  const NoSSR = closure_10.NoSSR;
  obj.children = closure_2().jsx(closure_13, {});
  return jsx(NoSSR, obj);

};
  closure_13 = function UnmatchedInner() {

  let jsxResult;
  let tmp3;
  const _default = closure_4().default;
  const state = _default.useState(false);
  [tmp3, ] = state;
  closure_1 = closure_6.useRouter();
  const navigation = closure_8.useNavigation();
  closure_2 = navigation;
  const pathname = closure_6.usePathname();
  closure_3 = closure_3().createURL(pathname);
  const _default2 = closure_4().default;
  const effect = _default2.useEffect(() => {

  closure_0(true);

}, []);
  const items = [];
  items[0] = navigation;
  const safeLayoutEffect = closure_11.useSafeLayoutEffect(() => {

  closure_2.setOptions({ title: "Not Found" });

}, items);
  const jsxs = closure_2().jsxs;
  const obj = { testID: "expo-router-unmatched", style: closure_15.container, children: null };
  const tmp8 = closure_15;
  const View = closure_5().View;
  const items1 = [, , , , ];
  items1[0] = closure_2().jsx(closure_14, {});
  const obj1 = { role: "heading", "aria-level": 1, style: closure_15.title, children: "Unmatched Route" };
  items1[1] = closure_2().jsx(closure_5().Text, obj1);
  const obj13 = { role: "heading", "aria-level": 2, style: null, children: "Page could not be found." };
  const items2 = [, ];
  ({ subtitle: arr3[0], secondaryText: arr3[1] } = closure_15);
  obj13.style = items2;
  items1[2] = closure_2().jsx(closure_5().Text, obj13);
  const jsx = closure_2().jsx;
  if (tmp3) {
    const obj14 = { href: null, replace: true };
    obj14.href = pathname;
    const Link = closure_7.Link;
    const Platform = closure_5().Platform;
    const obj15 = { native: null };
    obj15.native = { asChild: true };
    HermesBuiltin.arraySpread(obj14, Platform.select(obj15));
    const obj16 = { children: null };
    obj16.children = function children() { /* body not rendered: F9740 */ };
    obj14.children = closure_2().jsx(closure_9.Pressable, obj16);
    jsxResult = jsx(Link, obj14);
  } else {
    const obj17 = { style: null };
    const items3 = [, ];
    ({ pageLink: arr4[0], placeholder: arr4[1] } = tmp8);
    obj17.style = items3;
    jsxResult = jsx(closure_5().View, obj17);
  }
  items1[3] = jsxResult;
  const jsxs2 = closure_2().jsxs;
  const obj18 = { style: tmp8.linkContainer, children: null };
  const View2 = closure_5().View;
  const items4 = [, , ];
  const obj19 = { children() { /* body not rendered: F9741 */ } };
  items4[0] = closure_2().jsx(closure_9.Pressable, obj19);
  const obj20 = { style: null, children: "\u2022" };
  const items5 = [, ];
  ({ linkSeparator: arr6[0], secondaryText: arr6[1] } = tmp8);
  obj20.style = items5;
  items4[1] = closure_2().jsx(closure_5().Text, obj20);
  const obj21 = { href: "/_sitemap", replace: true };
  const jsx2 = closure_2().jsx;
  const Link2 = closure_7.Link;
  const Platform2 = closure_5().Platform;
  HermesBuiltin.arraySpread(obj21, Platform2.select({ native: { asChild: true } }));
  const obj22 = { children() {
  var arg0;

  let hovered;
  let pressed;
  ({ hovered, pressed } = arg0);
  const jsx = closure_2().jsx;
  const items = [, , , ];
  items[0] = closure_15.link;
  const Text = closure_5().Text;
  const Platform = closure_5().Platform;
  items[1] = Platform.select({ web: { transitionDuration: "200ms", opacity: 1 } });
  if (hovered) {
    hovered = { opacity: 0.8, textDecorationLine: "underline" };
  }
  items[2] = hovered;
  if (pressed) {
    pressed = { opacity: 0.8 };
  }
  items[3] = pressed;
  return jsx(Text, { style: items, children: "Sitemap" });

} };
  obj21.children = closure_2().jsx(closure_9.Pressable, obj22);
  items4[2] = jsx2(Link2, obj21);
  obj18.children = items4;
  items1[4] = jsxs2(View2, obj18);
  obj.children = items1;
  return jsxs(View, obj);

};
  closure_14 = function NotFoundAsset() {

  const jsx = closure_2().jsx;
  const obj = { source: null, style: null };
  const Image = closure_5().Image;
  obj.source = closure_0(closure_1[10]);
  obj.style = closure_15.image;
  return jsx(Image, obj);

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "Unmatched", obj);
  closure_6 = require(996);
  closure_7 = require(1030);
  closure_8 = require(881);
  closure_9 = require(1067);
  closure_10 = require(1066);
  closure_11 = require(870);
  const StyleSheet = closure_5().StyleSheet;
  const obj1 = { container: { flex: 1, backgroundColor: "black", padding: 24, paddingBottom: 64, alignItems: "center", justifyContent: "center" }, image: { width: 270, height: 168, resizeMode: "contain", marginBottom: 28 }, title: null, subtitle: null, pageLink: null, secondaryText: null, placeholder: null, linkContainer: null, link: null, linkSeparator: null };
  const obj4 = {};
  const create = StyleSheet.create;
  const Platform = closure_5().Platform;
  HermesBuiltin.arraySpread(obj4, Platform.select({ web: { fontSize: 64, lineHeight: 64 }, default: { fontSize: 56, lineHeight: 56 } }));
  obj4.color = "#fff";
  obj4.fontWeight = "800";
  obj4.textAlign = "center";
  obj1.title = obj4;
  obj1.subtitle = { fontSize: 34, marginTop: 4, marginBottom: 12, fontWeight: "200", textAlign: "center" };
  obj1.pageLink = { minHeight: 20 };
  obj1.secondaryText = { color: "#9ba1a6" };
  obj1.placeholder = { backgroundColor: "#9ba1a644", minWidth: 180, borderRadius: 5 };
  obj1.linkContainer = { marginTop: 28, flexDirection: "row", gap: 12 };
  obj1.link = { fontSize: 20, textAlign: "center", color: "#52a9ff" };
  obj1.linkSeparator = { fontSize: 20 };
  closure_15 = create(obj1);
}
