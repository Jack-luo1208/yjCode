function ReactServerErrorView(arg0) {
  const error = arg0.error;
  let str = closure_1_11[error.statusCode];
  String(error.statusCode);
  if (str > null) {
    str = "Server Error";
  }
  const headers = error.headers;
  const text = `${tmp}: ${str}`;
  const value = headers.get("cf-ray");
  const headers2 = error.headers;
  const value1 = headers2.get("Date");
  const jsxs = closure_1_2().jsxs;
  const obj = { style: { padding: 12, gap: 8 }, children: null };
  const View = closure_1_4().View;
  const jsx = closure_1_2().jsx;
  const obj1 = { selectable: true, allowFontScaling: true, style: null, children: null };
  const obj10 = { fontSize: null, fontWeight: "bold", marginBottom: 4, color: "white" };
  const Text = closure_1_4().Text;
  const Platform = closure_1_4().Platform;
  obj10.fontSize = Platform.select({ web: 24, default: 16 });
  obj1.style = obj10;
  obj1.children = text;
  const items = [, , , , , ];
  items[0] = jsx(Text, obj1);
  const jsx2 = closure_1_2().jsx;
  const obj11 = { testID: "router_error_message", scrollEnabled: true, multiline: true, editable: false, allowFontScaling: true, value: error.message, style: null };
  const obj12 = { borderColor: "rgba(255,255,255,0.5)", borderTopWidth: null, borderBottomWidth: null, paddingVertical: 4, maxHeight: 150, color: "white" };
  const TextInput = closure_1_4().TextInput;
  obj12.borderTopWidth = closure_1_4().StyleSheet.hairlineWidth;
  obj12.borderBottomWidth = closure_1_4().StyleSheet.hairlineWidth;
  obj11.style = obj12;
  items[1] = jsx2(TextInput, obj11);
  const tmp5 = closure_1_13;
  const obj13 = { title: "Code", right: error.statusCode };
  items[2] = closure_1_2().jsx(closure_1_13, obj13);
  let jsxResult = value;
  if (jsxResult) {
    const obj14 = { title: "ID", right: null };
    obj14.right = value;
    jsxResult = closure_1_2().jsx(tmp5, obj14);
  }
  items[3] = jsxResult;
  let jsxResult1 = value1;
  if (jsxResult1) {
    const obj15 = { title: "Date", right: null };
    obj15.right = value1;
    jsxResult1 = closure_1_2().jsx(tmp5, obj15);
  }
  items[4] = jsxResult1;
  let url = error.url;
  if (url) {
    const obj16 = { selectable: true, allowFontScaling: true, style: null, children: null };
    obj16.style = { fontSize: 14, opacity: 0.5, color: "white" };
    obj16.children = error.url;
    url = closure_1_2().jsx(closure_1_4().Text, obj16);
  }
  items[5] = url;
  obj.children = items;
  return jsxs(View, obj);
}
