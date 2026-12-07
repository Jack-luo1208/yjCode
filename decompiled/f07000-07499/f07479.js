function MessageBubble(arg0) {
  let jsxResult2;
  let t;
  let tResult;
  let tResult1;
  let theme;
  const message = arg0.message;
  closure_129_0 = message;
  ({ index: closure_129_1, onToggleReasoning: closure_129_2, onFork: closure_129_3, onCopy: closure_129_4 } = arg0);
  closure_129_5 = undefined;
  const streaming = arg0.streaming;
  const app = closure_1_5.useApp();
  ({ theme, t } = app);
  const role = message.role;
  if (message.contentKey) {
    tResult = t(message.contentKey);
  } else {
    tResult = message.content;
  }
  closure_129_5 = tResult;
  const obj = closure_1_17;
  const tmp3 = closure_1_1;
  let str = "stretch";
  const jsxs = closure_1_17.jsxs;
  const View = closure_1_1.View;
  if (role === "user") {
    str = "flex-end";
  }
  const obj1 = { style: null, children: null };
  const tmp4 = closure_1_16;
  const obj42 = { alignItems: str, gap: closure_1_16.space.xs };
  obj1.style = obj42;
  const obj43 = { style: { flexDirection: "row", alignItems: "center", gap: closure_1_16.space.sm }, children: null };
  const obj44 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: null };
  const jsxs2 = obj.jsxs;
  const View2 = tmp3.View;
  const jsx = obj.jsx;
  const Text = tmp3.Text;
  if (role === "user") {
    tResult1 = t("chat.you");
  } else {
    tResult1 = t("chat.assistant");
  }
  obj44.children = tResult1;
  const items = [, , , ];
  items[0] = jsx(Text, obj44);
  const obj45 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: closure_1_9.formatTime(message.at) };
  items[1] = obj.jsx(tmp3.Text, obj45);
  let jsxResult = null;
  if (message.model) {
    const obj46 = { tone: "muted", label: null };
    obj46.label = message.model;
    jsxResult = obj.jsx(closure_1_15.Tag, obj46);
  }
  items[2] = jsxResult;
  let jsx2Result = null;
  if (message.stopped) {
    const obj47 = { tone: "warn", label: null };
    const jsx2 = obj.jsx;
    const Tag = closure_1_15.Tag;
    obj47.label = t("chat.stoppedBadge");
    jsx2Result = jsx2(Tag, obj47);
  }
  items[3] = jsx2Result;
  obj43.children = items;
  const items1 = [, ];
  items1[0] = jsxs2(View2, obj43);
  const colors = theme.colors;
  const obj48 = { maxWidth: "92%", backgroundColor: role === "user" ? colors.brand : colors.surface, borderWidth: null, borderColor: null, borderRadius: null, borderBottomRightRadius: null, borderBottomLeftRadius: null, padding: null, gap: null };
  let num = 1;
  const jsxs3 = obj.jsxs;
  const View3 = tmp3.View;
  if (role === "user") {
    num = 0;
  }
  obj48.borderWidth = num;
  obj48.borderColor = theme.colors.line;
  obj48.borderRadius = tmp4.radius.card;
  let num2 = 4;
  let num3 = 4;
  if (role !== "user") {
    num3 = tmp4.radius.card;
  }
  obj48.borderBottomRightRadius = num3;
  if (role === "user") {
    num2 = tmp4.radius.card;
  }
  const obj49 = { style: obj48, children: null };
  obj48.borderBottomLeftRadius = num2;
  obj48.padding = tmp4.space.md;
  obj48.gap = tmp4.space.sm;
  let jsxs4Result = null;
  if (message.reasoning) {
    let tResult3;
    let tResult4;
    let str5 = "transparent";
    const jsxs4 = obj.jsxs;
    const View4 = tmp3.View;
    if (role !== "user") {
      str5 = theme.colors.surfaceAlt;
    }
    const obj50 = { style: null, children: null };
    const obj51 = { backgroundColor: null, borderRadius: null, padding: null, gap: 4 };
    obj51.backgroundColor = str5;
    obj51.borderRadius = tmp4.radius.chip;
    obj51.padding = tmp4.space.sm;
    obj50.style = obj51;
    const obj52 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, accessibilityState: null, style: null, children: null };
    obj52.onPress = function onPress() { /* body not rendered: F9913 */ };
    const jsxs5 = obj.jsxs;
    const Pressable = tmp3.Pressable;
    const tResult2 = t("chat.reasoning");
    if (message.reasoningOpen) {
      tResult3 = t("chat.collapse");
    } else {
      tResult3 = t("chat.expand");
    }
    const _HermesInternal = HermesInternal;
    obj52.accessibilityLabel = "" + tResult2 + " \u00B7 " + tResult3;
    const obj53 = { expanded: null };
    const _Boolean = Boolean;
    obj53.expanded = Boolean(message.reasoningOpen);
    obj52.accessibilityState = obj53;
    const obj54 = { minHeight: null, justifyContent: "center", flexDirection: "row", alignItems: "center", gap: null };
    obj54.minHeight = tmp4.MIN_TOUCH;
    obj54.gap = tmp4.space.xs;
    obj52.style = obj54;
    const obj55 = { style: null, children: null };
    const obj56 = { color: null, fontSize: null, fontWeight: "700" };
    obj56.color = theme.colors.ink2;
    obj56.fontSize = theme.font.caption;
    obj55.style = obj56;
    const jsx3 = obj.jsx;
    const Text2 = tmp3.Text;
    obj55.children = t("chat.reasoning");
    const items2 = [, ];
    items2[0] = jsx3(Text2, obj55);
    const obj57 = { style: null, children: null };
    const obj58 = { color: null, fontSize: null };
    obj58.color = theme.colors.ink3;
    obj58.fontSize = theme.font.micro;
    obj57.style = obj58;
    const jsx4 = obj.jsx;
    const Text3 = tmp3.Text;
    if (message.reasoningOpen) {
      tResult4 = t("chat.collapse");
    } else {
      tResult4 = t("chat.expand");
    }
    obj57.children = tResult4;
    items2[1] = jsx4(Text3, obj57);
    obj52.children = items2;
    const items3 = [, ];
    items3[0] = jsxs5(Pressable, obj52);
    let jsxResult1 = null;
    if (message.reasoningOpen) {
      const obj59 = { style: null, children: null };
      const obj60 = { color: null, fontSize: null, lineHeight: 19 };
      obj60.color = theme.colors.ink2;
      obj60.fontSize = theme.font.caption;
      obj59.style = obj60;
      obj59.children = message.reasoning;
      jsxResult1 = obj.jsx(tmp3.Text, obj59);
    }
    items3[1] = jsxResult1;
    obj50.children = items3;
    jsxs4Result = jsxs4(View4, obj50);
  }
  const items4 = [, , ];
  items4[0] = jsxs4Result;
  if (tResult.length > 0) {
    const colors2 = theme.colors;
    const obj61 = { selectable: true, style: null, children: null };
    const obj62 = { color: null, fontSize: null, lineHeight: 21 };
    obj62.color = role === "user" ? colors2.onBrand : colors2.ink;
    obj62.fontSize = theme.font.body;
    obj61.style = obj62;
    obj61.children = tResult;
    jsxResult2 = obj.jsx(tmp3.Text, obj61);
  } else {
    jsxResult2 = null;
    if (streaming) {
      const obj63 = { style: null, children: null };
      const obj64 = { flexDirection: "row", alignItems: "center", gap: null };
      obj64.gap = tmp4.space.sm;
      obj63.style = obj64;
      const obj65 = { size: "small", color: null };
      obj65.color = theme.colors.brand;
      const jsxs6 = obj.jsxs;
      const View5 = tmp3.View;
      const items5 = [, ];
      items5[0] = obj.jsx(tmp3.ActivityIndicator, obj65);
      const obj66 = { style: null, children: null };
      const obj67 = { color: null, fontSize: null };
      obj67.color = theme.colors.ink3;
      obj67.fontSize = theme.font.caption;
      obj66.style = obj67;
      const jsx5 = obj.jsx;
      const Text4 = tmp3.Text;
      obj66.children = t("chat.streaming");
      items5[1] = jsx5(Text4, obj66);
      obj63.children = items5;
      jsxResult2 = jsxs6(View5, obj63);
    }
  }
  items4[1] = jsxResult2;
  let jsxs7Result = null;
  if (role !== "user") {
    jsxs7Result = null;
    if (tResult.length > 0) {
      const obj68 = { style: null, children: null };
      const obj69 = { flexDirection: "row", gap: null, flexWrap: "wrap" };
      obj69.gap = tmp4.space.lg;
      obj68.style = obj69;
      const obj70 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
      obj70.onPress = function onPress() { /* body not rendered: F9914 */ };
      const jsxs7 = obj.jsxs;
      const View6 = tmp3.View;
      const jsx6 = obj.jsx;
      const Pressable2 = tmp3.Pressable;
      obj70.accessibilityLabel = t("chat.copyAnswer");
      const obj71 = { minHeight: null, justifyContent: "center" };
      obj71.minHeight = tmp4.MIN_TOUCH;
      obj70.style = obj71;
      const obj72 = { style: null, children: null };
      const obj73 = { color: null, fontSize: null, fontWeight: "700" };
      obj73.color = theme.colors.brand;
      obj73.fontSize = theme.font.micro;
      obj72.style = obj73;
      const jsx7 = obj.jsx;
      const Text5 = tmp3.Text;
      obj72.children = t("chat.copyAnswer");
      obj70.children = jsx7(Text5, obj72);
      const items6 = [, , ];
      items6[0] = jsx6(Pressable2, obj70);
      const obj74 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
      obj74.onPress = function onPress() { /* body not rendered: F9915 */ };
      const jsx8 = obj.jsx;
      const Pressable3 = tmp3.Pressable;
      obj74.accessibilityLabel = t("chat.fork");
      const obj75 = { minHeight: null, justifyContent: "center" };
      obj75.minHeight = tmp4.MIN_TOUCH;
      obj74.style = obj75;
      const obj76 = { style: null, children: null };
      const obj77 = { color: null, fontSize: null, fontWeight: "700" };
      obj77.color = theme.colors.brand;
      obj77.fontSize = theme.font.micro;
      obj76.style = obj77;
      const jsx9 = obj.jsx;
      const Text6 = tmp3.Text;
      obj76.children = t("chat.fork");
      obj74.children = jsx9(Text6, obj76);
      items6[1] = jsx8(Pressable3, obj74);
      const obj78 = { style: null, children: null };
      const obj79 = { color: null, fontSize: null, alignSelf: "center" };
      obj79.color = theme.colors.ink3;
      obj79.fontSize = theme.font.micro;
      obj78.style = obj79;
      const obj80 = { used: null };
      const jsx10 = obj.jsx;
      const Text7 = tmp3.Text;
      obj80.used = closure_1_8.formatCount(message.tokens);
      obj78.children = t("chat.contextTokens", obj80);
      items6[2] = jsx10(Text7, obj78);
      obj68.children = items6;
      jsxs7Result = jsxs7(View6, obj68);
    }
  }
  items4[2] = jsxs7Result;
  obj49.children = items4;
  items1[1] = jsxs3(View3, obj49);
  obj1.children = items1;
  return jsxs(View, obj1);
}
