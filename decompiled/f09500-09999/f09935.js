function f9935(arg0, arg1) {
  closure_0 = arg0;
  const obj = closure_1_11;
  const tmp2 = closure_1_1;
  let jsxResult = null;
  const jsxs = closure_1_11.jsxs;
  const View = closure_1_1.View;
  if (arg1 > 0) {
    jsxResult = obj.jsx(closure_1_5.Divider, {});
  }
  const items = [, ];
  items[0] = jsxResult;
  const obj1 = { onPress() { /* body not rendered: F10965 */ }, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
  let title = arg0.title;
  const jsxs2 = obj.jsxs;
  const Pressable = tmp2.Pressable;
  if (!title) {
    title = closure_1("common.untitled");
  }
  const tmp6 = closure_1;
  let str2 = "";
  const obj14 = { count: arg0.messages.length };
  obj1.accessibilityLabel = "" + title + " \u00B7 " + closure_1("chat.messageCount", obj14);
  obj1.style = function style() { /* body not rendered: F10966 */ };
  const obj15 = { style: null, children: null };
  const size = { width: 38, height: 38, borderRadius: closure_1_10.radius.control, backgroundColor: closure_0.colors.brandSoft, alignItems: "center", justifyContent: "center" };
  const tmp7 = closure_0;
  obj15.style = size;
  const jsx = obj.jsx;
  const View2 = tmp2.View;
  const obj16 = { style: { color: closure_0.colors.brand, fontSize: closure_0.font.h2 }, children: "\u25C7" };
  obj15.children = obj.jsx(tmp2.Text, obj16);
  const items1 = [, , , ];
  items1[0] = jsx(View2, obj15);
  const obj17 = { style: { flex: 1, gap: 3 }, children: null };
  const obj18 = { numberOfLines: 1, style: { color: closure_0.colors.ink, fontSize: closure_0.font.body, fontWeight: "700" }, children: null };
  let title2 = arg0.title;
  const jsxs3 = obj.jsxs;
  const View3 = tmp2.View;
  const jsx2 = obj.jsx;
  const Text = tmp2.Text;
  if (!title2) {
    title2 = tmp6("common.untitled");
  }
  obj18.children = title2;
  const items2 = [, ];
  items2[0] = jsx2(Text, obj18);
  const obj19 = { style: { color: tmp7.colors.ink3, fontSize: tmp7.font.micro }, children: null };
  const jsxs4 = obj.jsxs;
  const Text2 = tmp2.Text;
  const items3 = [, ];
  const obj20 = { count: arg0.messages.length };
  items3[0] = tmp6("chat.messageCount", obj20);
  if (arg0.messages[arg0.messages.length - 1]) {
    const _HermesInternal = HermesInternal;
    str2 = " \u00B7 " + closure_1_4.formatTime(tmp.at);
  }
  const obj21 = { children: null };
  items3[1] = str2;
  obj19.children = items3;
  items2[1] = jsxs4(Text2, obj19);
  obj17.children = items2;
  items1[1] = jsxs3(View3, obj17);
  const obj22 = { tone: "neutral", label: tmp6("chat.openSession") };
  items1[2] = obj.jsx(closure_1_9.Tag, obj22);
  const obj23 = { style: { color: tmp7.colors.ink3, fontSize: tmp7.font.h2 }, children: "\u203A" };
  items1[3] = obj.jsx(tmp2.Text, obj23);
  obj1.children = items1;
  items[1] = jsxs2(Pressable, obj1);
  obj21.children = items;
  return jsxs(View, obj21, arg0.id);
}
