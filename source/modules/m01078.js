module.exports = function f1080(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function _reactnativesafeareacontext() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

};
  closure_9 = function StandardErrorView() {
  var arg0;

  const error = arg0.error;
  const jsxs = closure_2().jsxs;
  const obj = { style: { marginBottom: 12, gap: 4, flexWrap: "nowrap" }, children: null };
  const View = closure_4().View;
  const items = [, ];
  const obj1 = { role: "heading", "aria-level": 1, style: closure_14.title, children: "Something went wrong" };
  items[0] = closure_2().jsx(closure_4().Text, obj1);
  const obj4 = { testID: "router_error_message", role: "heading", "aria-level": 2, style: closure_14.errorMessage, children: null };
  const items1 = ["Error: "];
  items1[1] = error.message;
  obj4.children = items1;
  items[1] = closure_2().jsxs(closure_4().Text, obj4);
  obj.children = items;
  return jsxs(View, obj);

};
  closure_10 = function ErrorBoundary() {
  var arg0;

  let error;
  let obj;
  let retry;
  try {
    error = arg0.error;
    retry = arg0.retry;
    obj = closure_3();
  } catch (e) {
    let SafeAreaView;
    let jsx2Result;
    if (obj.use(closure_6.BottomTabBarHeightContext)) {
      SafeAreaView = closure_4().View;
    } else {
      SafeAreaView = closure_5().SafeAreaView;
    }
    const tmp7 = error instanceof closure_7.ReactServerError;
    const jsx = closure_2().jsx;
    const obj1 = { style: null, children: null };
    obj1.style = closure_14.container;
    const View = closure_4().View;
    const obj8 = { style: null, children: null };
    obj8.style = { flex: 1, gap: 8, maxWidth: 720, marginHorizontal: "auto" };
    const jsxs = closure_2().jsxs;
    const jsx2 = closure_2().jsx;
    if (tmp7) {
      const obj9 = { error: null };
      obj9.error = error;
      jsx2Result = jsx2(closure_12, obj9);
    } else {
      const obj10 = { error: null };
      obj10.error = error;
      jsx2Result = jsx2(closure_9, obj10);
    }
    const items = [, , , ];
    items[0] = jsx2Result;
    const obj11 = { style: null };
    obj11.style = { flex: 1 };
    items[1] = closure_2().jsx(closure_4().View, obj11);
    items[2] = false;
    const obj12 = { testID: "router_error_retry", onPress: null, children: null };
    obj12.onPress = retry;
    obj12.children = function children() {
  var arg0;

  let hovered;
  let pressed;
  let str;
  ({ hovered, pressed } = arg0);
  const jsx = closure_2().jsx;
  const items = [, ];
  items[0] = closure_14.buttonInner;
  let obj = hovered;
  const View = closure_4().View;
  const tmp = closure_14;
  if (!hovered) {
    obj = pressed;
  }
  if (obj) {
    obj = { backgroundColor: "white" };
  }
  const obj1 = { style: items, children: null };
  items[1] = obj;
  const jsx2 = closure_2().jsx;
  const items1 = [, ];
  items1[0] = tmp.buttonText;
  const Text = closure_4().Text;
  if (hovered) {
    str = "black";
  } else {
    str = "white";
  }
  items1[1] = { color: str };
  obj1.children = jsx2(Text, { style: items1, children: "Retry" });
  return jsx(View, obj1);

};
    items[3] = closure_2().jsx(closure_8.Pressable, obj12);
    obj8.children = items;
    obj1.children = jsxs(SafeAreaView, obj8);
    return jsx(View, obj1);
  }

};
  closure_12 = function ReactServerErrorView() {
  var arg0;

  const error = arg0.error;
  let str = closure_11[error.statusCode];
  String(error.statusCode);
  if (str > null) {
    str = "Server Error";
  }
  const headers = error.headers;
  const text = `${tmp}: ${str}`;
  const value = headers.get("cf-ray");
  const headers2 = error.headers;
  const value1 = headers2.get("Date");
  const jsxs = closure_2().jsxs;
  const obj = { style: { padding: 12, gap: 8 }, children: null };
  const View = closure_4().View;
  const jsx = closure_2().jsx;
  const obj1 = { selectable: true, allowFontScaling: true, style: null, children: null };
  const obj10 = { fontSize: null, fontWeight: "bold", marginBottom: 4, color: "white" };
  const Text = closure_4().Text;
  const Platform = closure_4().Platform;
  obj10.fontSize = Platform.select({ web: 24, default: 16 });
  obj1.style = obj10;
  obj1.children = text;
  const items = [, , , , , ];
  items[0] = jsx(Text, obj1);
  const jsx2 = closure_2().jsx;
  const obj11 = { testID: "router_error_message", scrollEnabled: true, multiline: true, editable: false, allowFontScaling: true, value: error.message, style: null };
  const obj12 = { borderColor: "rgba(255,255,255,0.5)", borderTopWidth: null, borderBottomWidth: null, paddingVertical: 4, maxHeight: 150, color: "white" };
  const TextInput = closure_4().TextInput;
  obj12.borderTopWidth = closure_4().StyleSheet.hairlineWidth;
  obj12.borderBottomWidth = closure_4().StyleSheet.hairlineWidth;
  obj11.style = obj12;
  items[1] = jsx2(TextInput, obj11);
  const tmp5 = closure_13;
  const obj13 = { title: "Code", right: error.statusCode };
  items[2] = closure_2().jsx(closure_13, obj13);
  let jsxResult = value;
  if (jsxResult) {
    const obj14 = { title: "ID", right: null };
    obj14.right = value;
    jsxResult = closure_2().jsx(tmp5, obj14);
  }
  items[3] = jsxResult;
  let jsxResult1 = value1;
  if (jsxResult1) {
    const obj15 = { title: "Date", right: null };
    obj15.right = value1;
    jsxResult1 = closure_2().jsx(tmp5, obj15);
  }
  items[4] = jsxResult1;
  let url = error.url;
  if (url) {
    const obj16 = { selectable: true, allowFontScaling: true, style: null, children: null };
    obj16.style = { fontSize: 14, opacity: 0.5, color: "white" };
    obj16.children = error.url;
    url = closure_2().jsx(closure_4().Text, obj16);
  }
  items[5] = url;
  obj.children = items;
  return jsxs(View, obj);

};
  closure_13 = function InfoRow() {
  var arg0;

  const right = arg0.right;
  const obj = { fontSize: 16, color: "white" };
  const title = arg0.title;
  const jsxs = closure_2().jsxs;
  const obj1 = { style: { flexDirection: "row", justifyContent: "space-between" }, children: null };
  const View = closure_4().View;
  const items = [, ];
  items[0] = closure_2().jsx(closure_4().Text, { selectable: true, allowFontScaling: true, style: obj, children: title });
  let jsxResult = right;
  if (jsxResult) {
    const obj4 = { selectable: true, allowFontScaling: true, style: null, children: null };
    const items1 = [, ];
    items1[0] = obj;
    items1[1] = closure_14.code;
    obj4.style = items1;
    obj4.children = right;
    jsxResult = closure_2().jsx(closure_4().Text, obj4);
  }
  items[1] = jsxResult;
  obj1.children = items;
  return jsxs(View, obj1);

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "ErrorBoundary", obj);
  const _module = require(1030);
  closure_6 = require(912);
  closure_7 = require(938);
  closure_8 = require(1067);
  closure_11 = { 404: "NOT_FOUND", 500: "INTERNAL_SERVER_ERROR", 503: "SERVICE_UNAVAILABLE", 504: "GATEWAY_TIMEOUT" };
  const StyleSheet = closure_4().StyleSheet;
  const obj1 = { container: { flex: 1, backgroundColor: "black", padding: 24, alignItems: "stretch", justifyContent: "center" }, title: null, buttonText: null, buttonInner: null, code: null, errorMessage: null, subtitle: null, link: null };
  const obj7 = { color: "white", fontSize: null, fontWeight: "bold" };
  const create = StyleSheet.create;
  const Platform = closure_4().Platform;
  obj7.fontSize = Platform.select({ web: 32, default: 24 });
  obj1.title = obj7;
  const obj8 = { fontSize: 18, fontWeight: "bold", color: "black" };
  const Platform2 = closure_4().Platform;
  HermesBuiltin.arraySpread(obj8, Platform2.select({ web: { transitionDuration: "100ms" } }));
  obj1.buttonText = obj8;
  const obj9 = {};
  const Platform3 = closure_4().Platform;
  HermesBuiltin.arraySpread(obj9, Platform3.select({ web: { transitionDuration: "100ms" } }));
  obj9.paddingVertical = 12;
  obj9.paddingHorizontal = 24;
  obj9.borderColor = "white";
  obj9.borderWidth = 2;
  obj9.marginLeft = 8;
  obj9.justifyContent = "center";
  obj9.alignItems = "center";
  obj1.buttonInner = obj9;
  const obj10 = { fontFamily: null, fontWeight: "500" };
  const Platform4 = closure_4().Platform;
  obj10.fontFamily = Platform4.select({ default: "Courier", ios: "Courier New", android: "monospace" });
  obj1.code = obj10;
  obj1.errorMessage = { color: "white", fontSize: 16 };
  obj1.subtitle = { color: "white", fontSize: 14, marginBottom: 12 };
  obj1.link = { color: "rgba(255,255,255,0.4)", textDecorationStyle: "solid", textDecorationLine: "underline", fontSize: 14, textAlign: "center" };
  closure_14 = create(obj1);
}
