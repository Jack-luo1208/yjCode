module.exports = function f1147(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    class ChatDetailScreen {
      constructor() {
        closure_25 = function patchMessage() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_8(function() {
  var arg0;

  return arg0.map(() => {
  var arg0;

  let tmp2 = arg0;
  if (arg0.id >= closure_0) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    HermesBuiltin.arraySpread(obj, closure_1);
    tmp2 = obj;
  }
  return tmp2;

});

});

};
        closure_26 = function describeProviderError() { /* body not rendered: F9890 */ };
        closure_27 = function toggleReasoning() {
  var arg0;

  closure_129_0 = arg0.id;
  closure_129_1 = { reasoningOpen: !arg0.reasoningOpen };
  const obj = { reasoningOpen: !arg0.reasoningOpen };
  closure_8(function() {
  var arg0;

  return arg0.map(() => {
  var arg0;

  let tmp2 = arg0;
  if (arg0.id >= closure_0) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    HermesBuiltin.arraySpread(obj, closure_1);
    tmp2 = obj;
  }
  return tmp2;

});

});

};
        closure_28 = function handleCopy() {
  var arg0;

  return BUILTIN_58(function anon_0_handleCopy() { /* body not rendered: F10947 */ }, this, arguments);

};
        app = closure_5.useApp();
        ({ theme, t } = app);
        closure_0 = t;
        ({ activeProviderId: closure_1, activeModelId } = app);
        closure_2 = activeModelId;
        obj = closure_2;
        closure_3 = closure_2.useRouter();
        safeAreaInsets = closure_3.useSafeAreaInsets();
        localSearchParams = closure_2.useLocalSearchParams();
        str = "c_1";
        if (typeof localSearchParams.id === "string") {
          str = localSearchParams.id;
        }
        closure_4 = str;
        obj2 = closure_0;
        items = [];
        items[0] = str;
        memo = closure_0.useMemo(function() { /* body not rendered: F9897 */ }, items);
        state = closure_0.useState(memo.title);
        [tmp6, ] = state;
        state1 = obj2.useState(memo.messages);
        [arr2, ] = state1;
        state2 = obj2.useState([]);
        [arr3, ] = state2;
        state3 = obj2.useState("");
        [str2, tmp10] = state3;
        state4 = obj2.useState(false);
        [tmp12, ] = state4;
        state5 = obj2.useState(0);
        [bottom, ] = state5;
        effect = obj2.useEffect(() => { /* body not rendered: F9898 */ }, []);
        state6 = obj2.useState(null);
        [tmp16, ] = state6;
        state7 = obj2.useState(null);
        [tmp18, ] = state7;
        state8 = obj2.useState(false);
        [tmp20, ] = state8;
        state9 = obj2.useState(null);
        [tmp22, ] = state9;
        closure_20 = obj2.useRef(null);
        closure_21 = obj2.useRef(false);
        ref = obj2.useRef(null);
        closure_22 = ref;
        focusEffect = obj.useFocusEffect(obj2.useCallback(() => { /* body not rendered: F9899 */ }, []));
        items1 = [];
        items1[0] = str;
        effect1 = obj2.useEffect(function() { /* body not rendered: F9900 */ }, items1);
        items2 = [, , ];
        items2[0] = str;
        items2[1] = arr2;
        items2[2] = tResult;
        effect2 = obj2.useEffect(() => { /* body not rendered: F9901 */ }, items2);
        sum = arr2.reduce(function() { /* body not rendered: F9888 */ }, 0) + 820;
        tmp28 = closure_9;
        result = sum / closure_9.CONTEXT_WINDOW;
        found = arr3.find(() => {
  var arg0;

  return arg0.id === closure_1;

});
        closure_23 = found;
        hasItem = found;
        _Boolean = Boolean;
        if (found) {
          hasItem = activeModelId;
        }
        if (hasItem) {
          models = found.models;
          hasItem = models.includes(activeModelId);
        }
        _BooleanResult = _Boolean(hasItem);
        closure_24 = _BooleanResult;
        if (!tResult) {
          str3 = "chat.newChat";
          tResult = t("chat.newChat");
        }
        if (memo.forkedFrom) {
          obj1 = { title: null };
          obj1.title = memo.forkedFrom;
          str6 = "chat.forkOf";
          tResult1 = t("chat.forkOf", obj1);
        } else if (found) {
          obj43 = { provider: null };
          obj43.provider = found.name;
          str5 = "chat.providerLabel";
          tResult1 = t("chat.providerLabel", obj43);
        } else {
          str4 = "chat.noProvider";
          tResult1 = t("chat.noProvider");
        }
        obj5 = closure_17;
        obj44 = { title: tResult, subtitle: tResult1, onBack() {

  return closure_3.back();

}, scroll: false, right: null, footer: null, children: null };
        tmp34 = closure_1;
        obj45 = { onPress() {

  return closure_3.push("/models");

}, accessibilityRole: "button", accessibilityLabel: t("chat.selectModel"), style() {
  var arg0;

  const obj = { minHeight: closure_16.MIN_TOUCH, justifyContent: "center", opacity: null };
  let num = 1;
  if (arg0.pressed) {
    num = 0.6;
  }
  obj.opacity = num;
  return obj;

}, children: null };
        jsxs = closure_17.jsxs;
        Screen = closure_14.Screen;
        jsx = closure_17.jsx;
        Pressable = closure_1.Pressable;
        str7 = "warn";
        str8 = "warn";
        jsx2 = closure_17.jsx;
        Tag = closure_15.Tag;
        if (_BooleanResult) {
          str8 = "brand";
        }
        obj46 = { tone: str8, label: null };
        if (!activeModelId) {
          activeModelId = t("chat.selectModel");
        }
        obj46.label = activeModelId;
        obj45.children = jsx2(Tag, obj46);
        obj44.right = jsx(Pressable, obj45);
        obj47 = { borderTopWidth: 1, borderTopColor: theme.colors.line, backgroundColor: theme.colors.surface, paddingHorizontal: closure_16.space.xl, paddingTop: closure_16.space.sm, paddingBottom: null, gap: null };
        tmp35 = closure_16;
        jsxs2 = obj5.jsxs;
        View = tmp34.View;
        md = closure_16.space.md;
        if (bottom <= 0) {
          bottom = safeAreaInsets.bottom;
        }
        obj48 = { style: obj47, children: null };
        obj47.paddingBottom = md + bottom;
        obj47.gap = tmp35.space.sm;
        obj49 = { style: { flexDirection: "row", alignItems: "center", gap: tmp35.space.md }, children: null };
        obj50 = { style: { flex: 1 }, children: null };
        obj51 = { used: sum, limit: tmp28.CONTEXT_WINDOW, warningRatio: 0.8, label: t("chat.contextTitle"), rightLabel: null };
        jsxs3 = obj5.jsxs;
        View2 = tmp34.View;
        jsx3 = obj5.jsx;
        View3 = tmp34.View;
        jsx4 = obj5.jsx;
        QuotaBar = closure_10.QuotaBar;
        obj52 = { used: closure_8.formatCount(sum), max: closure_8.formatCount(tmp28.CONTEXT_WINDOW) };
        obj51.rightLabel = t("chat.contextUsage", obj52);
        obj50.children = jsx4(QuotaBar, obj51);
        items3 = [, ];
        items3[0] = jsx3(View3, obj50);
        obj53 = { onPress() {

  return closure_17(true);

}, accessibilityRole: "button", accessibilityLabel: t("chat.compress"), style: { minHeight: tmp35.MIN_TOUCH, justifyContent: "center" }, children: null };
        jsx5 = obj5.jsx;
        Pressable2 = tmp34.Pressable;
        jsx6 = obj5.jsx;
        Text = tmp34.Text;
        if (0.8 <= result) {
          brand = theme.colors.warn;
        } else {
          brand = theme.colors.brand;
        }
        obj54 = { style: { color: brand, fontSize: theme.font.caption, fontWeight: "700" }, children: t("chat.compress") };
        obj53.children = jsx6(Text, obj54);
        items3[1] = jsx5(Pressable2, obj53);
        obj49.children = items3;
        items4 = [, , ];
        items4[0] = jsxs3(View2, obj49);
        obj55 = { style: { flexDirection: "row", alignItems: "flex-end", gap: tmp35.space.sm }, children: null };
        obj56 = { value: str2, onChangeText: tmp10, placeholder: t("chat.placeholder"), placeholderTextColor: theme.colors.ink3, multiline: true, accessibilityLabel: t("chat.placeholder"), style: { flex: 1, minHeight: tmp35.MIN_TOUCH, maxHeight: 132, backgroundColor: theme.colors.inputBg, borderWidth: 1, borderColor: theme.colors.line, borderRadius: tmp35.radius.control, paddingHorizontal: tmp35.space.md, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.sm, color: theme.colors.ink, fontSize: theme.font.body } };
        jsxs4 = obj5.jsxs;
        View4 = tmp34.View;
        items5 = [, ];
        items5[0] = obj5.jsx(tmp34.TextInput, obj56);
        jsx7 = obj5.jsx;
        tmp36 = closure_13;
        PrimaryButton = closure_13.PrimaryButton;
        if (tmp12) {
          obj57 = { label: null, onPress: null, variant: "danger", compact: true, style: null };
          str10 = "chat.stop";
          handleStop = function handleStop() {

  closure_21.current = true;
  const current = closure_20.current;
  if (current <= null) {
    current.abort();
  }
  closure_13(false);
  closure_15(closure_0("chat.stopped"));

};
          obj57.label = t("chat.stop");
          obj57.onPress = handleStop;
          obj57.style = { minWidth: 72 };
          jsx7Result = jsx7(PrimaryButton, obj57);
          tmp38 = tmp36;
        } else {
          obj58 = { label: null, onPress: null, compact: true, disabled: null, style: null };
          str9 = "common.send";
          handleSend = function handleSend() {

  return BUILTIN_58(function anon_2_handleSend() { /* body not rendered: F10946 */ }, this, arguments);

};
          obj58.label = t("common.send");
          obj58.onPress = handleSend;
          obj58.disabled = str2.trim().length === 0;
          obj58.style = { minWidth: 72 };
          jsx7Result = jsx7(PrimaryButton, obj58);
          tmp38 = tmp36;
        }
        items5[1] = jsx7Result;
        obj55.children = items5;
        items4[1] = jsxs4(View4, obj55);
        jsxResult = null;
        if (tmp18) {
          obj59 = { accessibilityLiveRegion: "polite", style: null, children: null };
          obj60 = { color: null, fontSize: null };
          obj60.color = theme.colors.risk;
          obj60.fontSize = theme.font.micro;
          obj59.style = obj60;
          obj59.children = tmp18;
          jsxResult = obj5.jsx(tmp34.Text, obj59);
        }
        items4[2] = jsxResult;
        obj48.children = items4;
        obj44.footer = jsxs2(View, obj48);
        obj61 = { ref, style: { flex: 1 }, contentContainerStyle: { paddingHorizontal: tmp35.space.xl, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.xl, gap: tmp35.space.md }, keyboardShouldPersistTaps: "handled", onContentSizeChange() {

  const current = closure_22.current;
  let scrollToEndResult;
  if (current != null) {
    scrollToEndResult = current.scrollToEnd({ animated: true });
  }
  return scrollToEndResult;

}, showsVerticalScrollIndicator: false, children: null };
        jsx8Result = null;
        jsxs5 = obj5.jsxs;
        ScrollView = tmp34.ScrollView;
        if (!_BooleanResult) {
          tmp41 = closure_12;
          obj62 = { tone: "warn", title: null, message: null, action: null };
          str11 = "chat.modelRequiredTitle";
          jsx8 = obj5.jsx;
          Notice = closure_12.Notice;
          obj62.title = t("chat.modelRequiredTitle");
          str12 = "chat.modelRequired";
          obj62.message = t("chat.modelRequired");
          obj63 = { label: null, onPress: null, variant: "secondary", compact: true };
          jsx9 = obj5.jsx;
          PrimaryButton2 = tmp38.PrimaryButton;
          obj63.label = t("chat.selectModel");
          obj63.onPress = function onPress() {

  return closure_3.push("/models");

};
          obj62.action = jsx9(PrimaryButton2, obj63);
          jsx8Result = jsx8(Notice, obj62);
        }
        items6 = [, , ];
        items6[0] = jsx8Result;
        jsx15Result = null;
        if (0.8 <= result) {
          tmp46 = closure_12;
          num = 0.95;
          jsx15 = obj5.jsx;
          Notice2 = closure_12.Notice;
          if (0.95 <= result) {
            str7 = "risk";
          }
          obj64 = { tone: null, message: null, action: null };
          obj64.tone = str7;
          if (0.95 <= result) {
            str14 = "chat.contextCritical";
            tResult2 = t("chat.contextCritical");
          } else {
            str13 = "chat.contextWarn";
            tResult2 = t("chat.contextWarn");
          }
          obj64.message = tResult2;
          obj65 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
          obj65.onPress = function onPress() {

  return closure_17(true);

};
          jsx10 = obj5.jsx;
          Pressable3 = tmp34.Pressable;
          obj65.accessibilityLabel = t("chat.compress");
          obj66 = { minHeight: null, justifyContent: "center" };
          obj66.minHeight = tmp35.MIN_TOUCH;
          obj65.style = obj66;
          obj67 = { style: null, children: null };
          obj68 = { color: null, fontSize: null, fontWeight: "700" };
          obj68.color = theme.colors.brand;
          obj68.fontSize = theme.font.caption;
          obj67.style = obj68;
          jsx11 = obj5.jsx;
          Text2 = tmp34.Text;
          obj67.children = t("chat.compress");
          obj65.children = jsx11(Text2, obj67);
          obj64.action = jsx10(Pressable3, obj65);
          jsx15Result = jsx15(Notice2, obj64);
        }
        items6[1] = jsx15Result;
        if (arr2.length >= 0) {
          obj69 = { style: null, children: null };
          obj70 = { alignItems: "center", paddingVertical: null, gap: null };
          obj70.paddingVertical = tmp35.space.xxl;
          obj70.gap = tmp35.space.sm;
          obj69.style = obj70;
          obj71 = { style: null, children: null };
          obj72 = { color: null, fontSize: null, fontWeight: "700" };
          obj72.color = theme.colors.ink;
          obj72.fontSize = theme.font.h2;
          obj71.style = obj72;
          str15 = "chat.emptyTitle";
          jsxs6 = obj5.jsxs;
          View5 = tmp34.View;
          jsx12 = obj5.jsx;
          Text3 = tmp34.Text;
          obj71.children = t("chat.emptyTitle");
          items7 = [, ];
          items7[0] = jsx12(Text3, obj71);
          obj73 = { style: null, children: null };
          obj74 = { color: null, fontSize: null, textAlign: "center", maxWidth: 280 };
          obj74.color = theme.colors.ink3;
          obj74.fontSize = theme.font.caption;
          obj73.style = obj74;
          str16 = "chat.emptyHint";
          jsx13 = obj5.jsx;
          Text4 = tmp34.Text;
          obj73.children = t("chat.emptyHint");
          items7[1] = jsx13(Text4, obj73);
          obj69.children = items7;
          jsxs6Result = jsxs6(View5, obj69);
        } else {
          jsxs6Result = arr2.map(function() { /* body not rendered: F9910 */ });
        }
        items6[2] = jsxs6Result;
        obj61.children = items6;
        items8 = [, , , ];
        items8[0] = jsxs5(ScrollView, obj61);
        jsx14Result = null;
        if (tmp16) {
          obj75 = { style: null, children: null };
          rect = { position: "absolute", left: null, right: null, bottom: 200, backgroundColor: null, borderRadius: null, paddingVertical: null, paddingHorizontal: null };
          rect.left = tmp35.space.xl;
          rect.right = tmp35.space.xl;
          rect.backgroundColor = theme.colors.ink;
          rect.borderRadius = tmp35.radius.control;
          rect.paddingVertical = tmp35.space.sm;
          rect.paddingHorizontal = tmp35.space.lg;
          obj75.style = rect;
          obj76 = { accessibilityLiveRegion: "polite", style: null, children: null };
          obj77 = { color: null, fontSize: null };
          obj77.color = theme.colors.surface;
          obj77.fontSize = theme.font.caption;
          obj76.style = obj77;
          obj76.children = tmp16;
          jsx14 = obj5.jsx;
          View6 = tmp34.View;
          obj75.children = obj5.jsx(tmp34.Text, obj76);
          jsx14Result = jsx14(View6, obj75);
        }
        items8[1] = jsx14Result;
        obj78 = { visible: tmp20, title: t("chat.compressTitle"), message: t("chat.compressBody"), confirmLabel: t("common.done"), cancelLabel: t("common.cancel"), onConfirm: null, onCancel() {

  return closure_17(false);

} };
        handleFork = function handleFork() { /* body not rendered: F9894 */ };
        handleCompress = function handleCompress() {

  closure_17(false);
  closure_15(closure_0("chat.compressUnavailable"));

};
        obj78.onConfirm = handleCompress;
        items8[2] = obj5.jsx(closure_11.ConfirmSheet, obj78);
        obj79 = { visible: tmp22 !== null, title: t("chat.fork"), message: t("chat.forkHint"), confirmLabel: t("common.confirm"), onConfirm: handleFork, onCancel() {

  return closure_19(null);

} };
        items8[3] = obj5.jsx(closure_11.ConfirmSheet, obj79);
        obj44.children = items8;
        return jsxs(Screen, obj44);
      }
    }
  } catch (e) {
    let tmp8;
    closure_18 = ChatDetailScreen;
    closure_19 = function MessageBubble() {
  var arg0;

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
  const app = closure_5.useApp();
  ({ theme, t } = app);
  const role = message.role;
  if (message.contentKey) {
    tResult = t(message.contentKey);
  } else {
    tResult = message.content;
  }
  closure_129_5 = tResult;
  const obj = closure_17;
  const tmp3 = closure_1;
  let str = "stretch";
  const jsxs = closure_17.jsxs;
  const View = closure_1.View;
  if (role === "user") {
    str = "flex-end";
  }
  const obj1 = { style: null, children: null };
  const tmp4 = closure_16;
  const obj42 = { alignItems: str, gap: closure_16.space.xs };
  obj1.style = obj42;
  const obj43 = { style: { flexDirection: "row", alignItems: "center", gap: closure_16.space.sm }, children: null };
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
  const obj45 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: closure_9.formatTime(message.at) };
  items[1] = obj.jsx(tmp3.Text, obj45);
  let jsxResult = null;
  if (message.model) {
    const obj46 = { tone: "muted", label: null };
    obj46.label = message.model;
    jsxResult = obj.jsx(closure_15.Tag, obj46);
  }
  items[2] = jsxResult;
  let jsx2Result = null;
  if (message.stopped) {
    const obj47 = { tone: "warn", label: null };
    const jsx2 = obj.jsx;
    const Tag = closure_15.Tag;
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
    obj52.onPress = function onPress() {

  return closure_2(closure_0);

};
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
      obj70.onPress = function onPress() {

  return closure_4(closure_5);

};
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
      obj74.onPress = function onPress() {

  return closure_3(closure_1);

};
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
      obj80.used = closure_8.formatCount(message.tokens);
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

};
    class ChatDetailScreen {
      constructor() {
        closure_25 = function patchMessage() { /* body not rendered: F9889 */ };
        closure_26 = function describeProviderError() { /* body not rendered: F9890 */ };
        closure_27 = function toggleReasoning() { /* body not rendered: F9893 */ };
        closure_28 = function handleCopy() { /* body not rendered: F9896 */ };
        app = closure_5.useApp();
        ({ theme, t } = app);
        closure_0 = t;
        ({ activeProviderId: closure_1, activeModelId } = app);
        closure_2 = activeModelId;
        obj = closure_2;
        closure_3 = closure_2.useRouter();
        safeAreaInsets = closure_3.useSafeAreaInsets();
        localSearchParams = closure_2.useLocalSearchParams();
        str = "c_1";
        if (typeof localSearchParams.id === "string") {
          str = localSearchParams.id;
        }
        closure_4 = str;
        obj2 = closure_0;
        items = [];
        items[0] = str;
        memo = closure_0.useMemo(function() { /* body not rendered: F9897 */ }, items);
        state = closure_0.useState(memo.title);
        [tmp6, ] = state;
        state1 = obj2.useState(memo.messages);
        [arr2, ] = state1;
        state2 = obj2.useState([]);
        [arr3, ] = state2;
        state3 = obj2.useState("");
        [str2, tmp10] = state3;
        state4 = obj2.useState(false);
        [tmp12, ] = state4;
        state5 = obj2.useState(0);
        [bottom, ] = state5;
        effect = obj2.useEffect(() => { /* body not rendered: F9898 */ }, []);
        state6 = obj2.useState(null);
        [tmp16, ] = state6;
        state7 = obj2.useState(null);
        [tmp18, ] = state7;
        state8 = obj2.useState(false);
        [tmp20, ] = state8;
        state9 = obj2.useState(null);
        [tmp22, ] = state9;
        closure_20 = obj2.useRef(null);
        closure_21 = obj2.useRef(false);
        ref = obj2.useRef(null);
        closure_22 = ref;
        focusEffect = obj.useFocusEffect(obj2.useCallback(() => { /* body not rendered: F9899 */ }, []));
        items1 = [];
        items1[0] = str;
        effect1 = obj2.useEffect(function() { /* body not rendered: F9900 */ }, items1);
        items2 = [, , ];
        items2[0] = str;
        items2[1] = arr2;
        items2[2] = tResult;
        effect2 = obj2.useEffect(() => { /* body not rendered: F9901 */ }, items2);
        sum = arr2.reduce(function() { /* body not rendered: F9888 */ }, 0) + 820;
        tmp28 = closure_9;
        result = sum / closure_9.CONTEXT_WINDOW;
        found = arr3.find(() => { /* body not rendered: F9902 */ });
        closure_23 = found;
        hasItem = found;
        _Boolean = Boolean;
        if (found) {
          hasItem = activeModelId;
        }
        if (hasItem) {
          models = found.models;
          hasItem = models.includes(activeModelId);
        }
        _BooleanResult = _Boolean(hasItem);
        closure_24 = _BooleanResult;
        if (!tResult) {
          str3 = "chat.newChat";
          tResult = t("chat.newChat");
        }
        if (memo.forkedFrom) {
          obj1 = { title: null };
          obj1.title = memo.forkedFrom;
          str6 = "chat.forkOf";
          tResult1 = t("chat.forkOf", obj1);
        } else if (found) {
          obj43 = { provider: null };
          obj43.provider = found.name;
          str5 = "chat.providerLabel";
          tResult1 = t("chat.providerLabel", obj43);
        } else {
          str4 = "chat.noProvider";
          tResult1 = t("chat.noProvider");
        }
        obj5 = closure_17;
        obj44 = { title: tResult, subtitle: tResult1, onBack() { /* body not rendered: F9903 */ }, scroll: false, right: null, footer: null, children: null };
        tmp34 = closure_1;
        obj45 = { onPress() { /* body not rendered: F9904 */ }, accessibilityRole: "button", accessibilityLabel: t("chat.selectModel"), style() { /* body not rendered: F9905 */ }, children: null };
        jsxs = closure_17.jsxs;
        Screen = closure_14.Screen;
        jsx = closure_17.jsx;
        Pressable = closure_1.Pressable;
        str7 = "warn";
        str8 = "warn";
        jsx2 = closure_17.jsx;
        Tag = closure_15.Tag;
        if (_BooleanResult) {
          str8 = "brand";
        }
        obj46 = { tone: str8, label: null };
        if (!activeModelId) {
          activeModelId = t("chat.selectModel");
        }
        obj46.label = activeModelId;
        obj45.children = jsx2(Tag, obj46);
        obj44.right = jsx(Pressable, obj45);
        obj47 = { borderTopWidth: 1, borderTopColor: theme.colors.line, backgroundColor: theme.colors.surface, paddingHorizontal: closure_16.space.xl, paddingTop: closure_16.space.sm, paddingBottom: null, gap: null };
        tmp35 = closure_16;
        jsxs2 = obj5.jsxs;
        View = tmp34.View;
        md = closure_16.space.md;
        if (bottom <= 0) {
          bottom = safeAreaInsets.bottom;
        }
        obj48 = { style: obj47, children: null };
        obj47.paddingBottom = md + bottom;
        obj47.gap = tmp35.space.sm;
        obj49 = { style: { flexDirection: "row", alignItems: "center", gap: tmp35.space.md }, children: null };
        obj50 = { style: { flex: 1 }, children: null };
        obj51 = { used: sum, limit: tmp28.CONTEXT_WINDOW, warningRatio: 0.8, label: t("chat.contextTitle"), rightLabel: null };
        jsxs3 = obj5.jsxs;
        View2 = tmp34.View;
        jsx3 = obj5.jsx;
        View3 = tmp34.View;
        jsx4 = obj5.jsx;
        QuotaBar = closure_10.QuotaBar;
        obj52 = { used: closure_8.formatCount(sum), max: closure_8.formatCount(tmp28.CONTEXT_WINDOW) };
        obj51.rightLabel = t("chat.contextUsage", obj52);
        obj50.children = jsx4(QuotaBar, obj51);
        items3 = [, ];
        items3[0] = jsx3(View3, obj50);
        obj53 = { onPress() { /* body not rendered: F9906 */ }, accessibilityRole: "button", accessibilityLabel: t("chat.compress"), style: { minHeight: tmp35.MIN_TOUCH, justifyContent: "center" }, children: null };
        jsx5 = obj5.jsx;
        Pressable2 = tmp34.Pressable;
        jsx6 = obj5.jsx;
        Text = tmp34.Text;
        if (0.8 <= result) {
          brand = theme.colors.warn;
        } else {
          brand = theme.colors.brand;
        }
        obj54 = { style: { color: brand, fontSize: theme.font.caption, fontWeight: "700" }, children: t("chat.compress") };
        obj53.children = jsx6(Text, obj54);
        items3[1] = jsx5(Pressable2, obj53);
        obj49.children = items3;
        items4 = [, , ];
        items4[0] = jsxs3(View2, obj49);
        obj55 = { style: { flexDirection: "row", alignItems: "flex-end", gap: tmp35.space.sm }, children: null };
        obj56 = { value: str2, onChangeText: tmp10, placeholder: t("chat.placeholder"), placeholderTextColor: theme.colors.ink3, multiline: true, accessibilityLabel: t("chat.placeholder"), style: { flex: 1, minHeight: tmp35.MIN_TOUCH, maxHeight: 132, backgroundColor: theme.colors.inputBg, borderWidth: 1, borderColor: theme.colors.line, borderRadius: tmp35.radius.control, paddingHorizontal: tmp35.space.md, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.sm, color: theme.colors.ink, fontSize: theme.font.body } };
        jsxs4 = obj5.jsxs;
        View4 = tmp34.View;
        items5 = [, ];
        items5[0] = obj5.jsx(tmp34.TextInput, obj56);
        jsx7 = obj5.jsx;
        tmp36 = closure_13;
        PrimaryButton = closure_13.PrimaryButton;
        if (tmp12) {
          obj57 = { label: null, onPress: null, variant: "danger", compact: true, style: null };
          str10 = "chat.stop";
          handleStop = function handleStop() { /* body not rendered: F9892 */ };
          obj57.label = t("chat.stop");
          obj57.onPress = handleStop;
          obj57.style = { minWidth: 72 };
          jsx7Result = jsx7(PrimaryButton, obj57);
          tmp38 = tmp36;
        } else {
          obj58 = { label: null, onPress: null, compact: true, disabled: null, style: null };
          str9 = "common.send";
          handleSend = function handleSend() { /* body not rendered: F9891 */ };
          obj58.label = t("common.send");
          obj58.onPress = handleSend;
          obj58.disabled = str2.trim().length === 0;
          obj58.style = { minWidth: 72 };
          jsx7Result = jsx7(PrimaryButton, obj58);
          tmp38 = tmp36;
        }
        items5[1] = jsx7Result;
        obj55.children = items5;
        items4[1] = jsxs4(View4, obj55);
        jsxResult = null;
        if (tmp18) {
          obj59 = { accessibilityLiveRegion: "polite", style: null, children: null };
          obj60 = { color: null, fontSize: null };
          obj60.color = theme.colors.risk;
          obj60.fontSize = theme.font.micro;
          obj59.style = obj60;
          obj59.children = tmp18;
          jsxResult = obj5.jsx(tmp34.Text, obj59);
        }
        items4[2] = jsxResult;
        obj48.children = items4;
        obj44.footer = jsxs2(View, obj48);
        obj61 = { ref, style: { flex: 1 }, contentContainerStyle: { paddingHorizontal: tmp35.space.xl, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.xl, gap: tmp35.space.md }, keyboardShouldPersistTaps: "handled", onContentSizeChange() { /* body not rendered: F9907 */ }, showsVerticalScrollIndicator: false, children: null };
        jsx8Result = null;
        jsxs5 = obj5.jsxs;
        ScrollView = tmp34.ScrollView;
        if (!_BooleanResult) {
          tmp41 = closure_12;
          obj62 = { tone: "warn", title: null, message: null, action: null };
          str11 = "chat.modelRequiredTitle";
          jsx8 = obj5.jsx;
          Notice = closure_12.Notice;
          obj62.title = t("chat.modelRequiredTitle");
          str12 = "chat.modelRequired";
          obj62.message = t("chat.modelRequired");
          obj63 = { label: null, onPress: null, variant: "secondary", compact: true };
          jsx9 = obj5.jsx;
          PrimaryButton2 = tmp38.PrimaryButton;
          obj63.label = t("chat.selectModel");
          obj63.onPress = function onPress() { /* body not rendered: F9908 */ };
          obj62.action = jsx9(PrimaryButton2, obj63);
          jsx8Result = jsx8(Notice, obj62);
        }
        items6 = [, , ];
        items6[0] = jsx8Result;
        jsx15Result = null;
        if (0.8 <= result) {
          tmp46 = closure_12;
          num = 0.95;
          jsx15 = obj5.jsx;
          Notice2 = closure_12.Notice;
          if (0.95 <= result) {
            str7 = "risk";
          }
          obj64 = { tone: null, message: null, action: null };
          obj64.tone = str7;
          if (0.95 <= result) {
            str14 = "chat.contextCritical";
            tResult2 = t("chat.contextCritical");
          } else {
            str13 = "chat.contextWarn";
            tResult2 = t("chat.contextWarn");
          }
          obj64.message = tResult2;
          obj65 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
          obj65.onPress = function onPress() { /* body not rendered: F9909 */ };
          jsx10 = obj5.jsx;
          Pressable3 = tmp34.Pressable;
          obj65.accessibilityLabel = t("chat.compress");
          obj66 = { minHeight: null, justifyContent: "center" };
          obj66.minHeight = tmp35.MIN_TOUCH;
          obj65.style = obj66;
          obj67 = { style: null, children: null };
          obj68 = { color: null, fontSize: null, fontWeight: "700" };
          obj68.color = theme.colors.brand;
          obj68.fontSize = theme.font.caption;
          obj67.style = obj68;
          jsx11 = obj5.jsx;
          Text2 = tmp34.Text;
          obj67.children = t("chat.compress");
          obj65.children = jsx11(Text2, obj67);
          obj64.action = jsx10(Pressable3, obj65);
          jsx15Result = jsx15(Notice2, obj64);
        }
        items6[1] = jsx15Result;
        if (arr2.length >= 0) {
          obj69 = { style: null, children: null };
          obj70 = { alignItems: "center", paddingVertical: null, gap: null };
          obj70.paddingVertical = tmp35.space.xxl;
          obj70.gap = tmp35.space.sm;
          obj69.style = obj70;
          obj71 = { style: null, children: null };
          obj72 = { color: null, fontSize: null, fontWeight: "700" };
          obj72.color = theme.colors.ink;
          obj72.fontSize = theme.font.h2;
          obj71.style = obj72;
          str15 = "chat.emptyTitle";
          jsxs6 = obj5.jsxs;
          View5 = tmp34.View;
          jsx12 = obj5.jsx;
          Text3 = tmp34.Text;
          obj71.children = t("chat.emptyTitle");
          items7 = [, ];
          items7[0] = jsx12(Text3, obj71);
          obj73 = { style: null, children: null };
          obj74 = { color: null, fontSize: null, textAlign: "center", maxWidth: 280 };
          obj74.color = theme.colors.ink3;
          obj74.fontSize = theme.font.caption;
          obj73.style = obj74;
          str16 = "chat.emptyHint";
          jsx13 = obj5.jsx;
          Text4 = tmp34.Text;
          obj73.children = t("chat.emptyHint");
          items7[1] = jsx13(Text4, obj73);
          obj69.children = items7;
          jsxs6Result = jsxs6(View5, obj69);
        } else {
          jsxs6Result = arr2.map(function() { /* body not rendered: F9910 */ });
        }
        items6[2] = jsxs6Result;
        obj61.children = items6;
        items8 = [, , , ];
        items8[0] = jsxs5(ScrollView, obj61);
        jsx14Result = null;
        if (tmp16) {
          obj75 = { style: null, children: null };
          rect = { position: "absolute", left: null, right: null, bottom: 200, backgroundColor: null, borderRadius: null, paddingVertical: null, paddingHorizontal: null };
          rect.left = tmp35.space.xl;
          rect.right = tmp35.space.xl;
          rect.backgroundColor = theme.colors.ink;
          rect.borderRadius = tmp35.radius.control;
          rect.paddingVertical = tmp35.space.sm;
          rect.paddingHorizontal = tmp35.space.lg;
          obj75.style = rect;
          obj76 = { accessibilityLiveRegion: "polite", style: null, children: null };
          obj77 = { color: null, fontSize: null };
          obj77.color = theme.colors.surface;
          obj77.fontSize = theme.font.caption;
          obj76.style = obj77;
          obj76.children = tmp16;
          jsx14 = obj5.jsx;
          View6 = tmp34.View;
          obj75.children = obj5.jsx(tmp34.Text, obj76);
          jsx14Result = jsx14(View6, obj75);
        }
        items8[1] = jsx14Result;
        obj78 = { visible: tmp20, title: t("chat.compressTitle"), message: t("chat.compressBody"), confirmLabel: t("common.done"), cancelLabel: t("common.cancel"), onConfirm: null, onCancel() { /* body not rendered: F9911 */ } };
        handleFork = function handleFork() { /* body not rendered: F9894 */ };
        handleCompress = function handleCompress() { /* body not rendered: F9895 */ };
        obj78.onConfirm = handleCompress;
        items8[2] = obj5.jsx(closure_11.ConfirmSheet, obj78);
        obj79 = { visible: tmp22 !== null, title: t("chat.fork"), message: t("chat.forkHint"), confirmLabel: t("common.confirm"), onConfirm: handleFork, onCancel() { /* body not rendered: F9912 */ } };
        items8[3] = obj5.jsx(closure_11.ConfirmSheet, obj79);
        obj44.children = items8;
        return jsxs(Screen, obj44);
      }
    }
    const _Object = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_18;

};
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(50);
    closure_1 = require(300);
    closure_2 = require(599);
    closure_3 = require(603);
    const _module = require(1146);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object2 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10943 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      class ChatDetailScreen {
        constructor() {
          closure_25 = function patchMessage() { /* body not rendered: F9889 */ };
          closure_26 = function describeProviderError() { /* body not rendered: F9890 */ };
          closure_27 = function toggleReasoning() { /* body not rendered: F9893 */ };
          closure_28 = function handleCopy() { /* body not rendered: F9896 */ };
          app = closure_5.useApp();
          ({ theme, t } = app);
          closure_0 = t;
          ({ activeProviderId: closure_1, activeModelId } = app);
          closure_2 = activeModelId;
          obj = closure_2;
          closure_3 = closure_2.useRouter();
          safeAreaInsets = closure_3.useSafeAreaInsets();
          localSearchParams = closure_2.useLocalSearchParams();
          str = "c_1";
          if (typeof localSearchParams.id === "string") {
            str = localSearchParams.id;
          }
          closure_4 = str;
          obj2 = closure_0;
          items = [];
          items[0] = str;
          memo = closure_0.useMemo(function() { /* body not rendered: F9897 */ }, items);
          state = closure_0.useState(memo.title);
          [tmp6, ] = state;
          state1 = obj2.useState(memo.messages);
          [arr2, ] = state1;
          state2 = obj2.useState([]);
          [arr3, ] = state2;
          state3 = obj2.useState("");
          [str2, tmp10] = state3;
          state4 = obj2.useState(false);
          [tmp12, ] = state4;
          state5 = obj2.useState(0);
          [bottom, ] = state5;
          effect = obj2.useEffect(() => { /* body not rendered: F9898 */ }, []);
          state6 = obj2.useState(null);
          [tmp16, ] = state6;
          state7 = obj2.useState(null);
          [tmp18, ] = state7;
          state8 = obj2.useState(false);
          [tmp20, ] = state8;
          state9 = obj2.useState(null);
          [tmp22, ] = state9;
          closure_20 = obj2.useRef(null);
          closure_21 = obj2.useRef(false);
          ref = obj2.useRef(null);
          closure_22 = ref;
          focusEffect = obj.useFocusEffect(obj2.useCallback(() => { /* body not rendered: F9899 */ }, []));
          items1 = [];
          items1[0] = str;
          effect1 = obj2.useEffect(function() { /* body not rendered: F9900 */ }, items1);
          items2 = [, , ];
          items2[0] = str;
          items2[1] = arr2;
          items2[2] = tResult;
          effect2 = obj2.useEffect(() => { /* body not rendered: F9901 */ }, items2);
          sum = arr2.reduce(function() { /* body not rendered: F9888 */ }, 0) + 820;
          tmp28 = closure_9;
          result = sum / closure_9.CONTEXT_WINDOW;
          found = arr3.find(() => { /* body not rendered: F9902 */ });
          closure_23 = found;
          hasItem = found;
          _Boolean = Boolean;
          if (found) {
            hasItem = activeModelId;
          }
          if (hasItem) {
            models = found.models;
            hasItem = models.includes(activeModelId);
          }
          _BooleanResult = _Boolean(hasItem);
          closure_24 = _BooleanResult;
          if (!tResult) {
            str3 = "chat.newChat";
            tResult = t("chat.newChat");
          }
          if (memo.forkedFrom) {
            obj1 = { title: null };
            obj1.title = memo.forkedFrom;
            str6 = "chat.forkOf";
            tResult1 = t("chat.forkOf", obj1);
          } else if (found) {
            obj43 = { provider: null };
            obj43.provider = found.name;
            str5 = "chat.providerLabel";
            tResult1 = t("chat.providerLabel", obj43);
          } else {
            str4 = "chat.noProvider";
            tResult1 = t("chat.noProvider");
          }
          obj5 = closure_17;
          obj44 = { title: tResult, subtitle: tResult1, onBack() { /* body not rendered: F9903 */ }, scroll: false, right: null, footer: null, children: null };
          tmp34 = closure_1;
          obj45 = { onPress() { /* body not rendered: F9904 */ }, accessibilityRole: "button", accessibilityLabel: t("chat.selectModel"), style() { /* body not rendered: F9905 */ }, children: null };
          jsxs = closure_17.jsxs;
          Screen = closure_14.Screen;
          jsx = closure_17.jsx;
          Pressable = closure_1.Pressable;
          str7 = "warn";
          str8 = "warn";
          jsx2 = closure_17.jsx;
          Tag = closure_15.Tag;
          if (_BooleanResult) {
            str8 = "brand";
          }
          obj46 = { tone: str8, label: null };
          if (!activeModelId) {
            activeModelId = t("chat.selectModel");
          }
          obj46.label = activeModelId;
          obj45.children = jsx2(Tag, obj46);
          obj44.right = jsx(Pressable, obj45);
          obj47 = { borderTopWidth: 1, borderTopColor: theme.colors.line, backgroundColor: theme.colors.surface, paddingHorizontal: closure_16.space.xl, paddingTop: closure_16.space.sm, paddingBottom: null, gap: null };
          tmp35 = closure_16;
          jsxs2 = obj5.jsxs;
          View = tmp34.View;
          md = closure_16.space.md;
          if (bottom <= 0) {
            bottom = safeAreaInsets.bottom;
          }
          obj48 = { style: obj47, children: null };
          obj47.paddingBottom = md + bottom;
          obj47.gap = tmp35.space.sm;
          obj49 = { style: { flexDirection: "row", alignItems: "center", gap: tmp35.space.md }, children: null };
          obj50 = { style: { flex: 1 }, children: null };
          obj51 = { used: sum, limit: tmp28.CONTEXT_WINDOW, warningRatio: 0.8, label: t("chat.contextTitle"), rightLabel: null };
          jsxs3 = obj5.jsxs;
          View2 = tmp34.View;
          jsx3 = obj5.jsx;
          View3 = tmp34.View;
          jsx4 = obj5.jsx;
          QuotaBar = closure_10.QuotaBar;
          obj52 = { used: closure_8.formatCount(sum), max: closure_8.formatCount(tmp28.CONTEXT_WINDOW) };
          obj51.rightLabel = t("chat.contextUsage", obj52);
          obj50.children = jsx4(QuotaBar, obj51);
          items3 = [, ];
          items3[0] = jsx3(View3, obj50);
          obj53 = { onPress() { /* body not rendered: F9906 */ }, accessibilityRole: "button", accessibilityLabel: t("chat.compress"), style: { minHeight: tmp35.MIN_TOUCH, justifyContent: "center" }, children: null };
          jsx5 = obj5.jsx;
          Pressable2 = tmp34.Pressable;
          jsx6 = obj5.jsx;
          Text = tmp34.Text;
          if (0.8 <= result) {
            brand = theme.colors.warn;
          } else {
            brand = theme.colors.brand;
          }
          obj54 = { style: { color: brand, fontSize: theme.font.caption, fontWeight: "700" }, children: t("chat.compress") };
          obj53.children = jsx6(Text, obj54);
          items3[1] = jsx5(Pressable2, obj53);
          obj49.children = items3;
          items4 = [, , ];
          items4[0] = jsxs3(View2, obj49);
          obj55 = { style: { flexDirection: "row", alignItems: "flex-end", gap: tmp35.space.sm }, children: null };
          obj56 = { value: str2, onChangeText: tmp10, placeholder: t("chat.placeholder"), placeholderTextColor: theme.colors.ink3, multiline: true, accessibilityLabel: t("chat.placeholder"), style: { flex: 1, minHeight: tmp35.MIN_TOUCH, maxHeight: 132, backgroundColor: theme.colors.inputBg, borderWidth: 1, borderColor: theme.colors.line, borderRadius: tmp35.radius.control, paddingHorizontal: tmp35.space.md, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.sm, color: theme.colors.ink, fontSize: theme.font.body } };
          jsxs4 = obj5.jsxs;
          View4 = tmp34.View;
          items5 = [, ];
          items5[0] = obj5.jsx(tmp34.TextInput, obj56);
          jsx7 = obj5.jsx;
          tmp36 = closure_13;
          PrimaryButton = closure_13.PrimaryButton;
          if (tmp12) {
            obj57 = { label: null, onPress: null, variant: "danger", compact: true, style: null };
            str10 = "chat.stop";
            handleStop = function handleStop() { /* body not rendered: F9892 */ };
            obj57.label = t("chat.stop");
            obj57.onPress = handleStop;
            obj57.style = { minWidth: 72 };
            jsx7Result = jsx7(PrimaryButton, obj57);
            tmp38 = tmp36;
          } else {
            obj58 = { label: null, onPress: null, compact: true, disabled: null, style: null };
            str9 = "common.send";
            handleSend = function handleSend() { /* body not rendered: F9891 */ };
            obj58.label = t("common.send");
            obj58.onPress = handleSend;
            obj58.disabled = str2.trim().length === 0;
            obj58.style = { minWidth: 72 };
            jsx7Result = jsx7(PrimaryButton, obj58);
            tmp38 = tmp36;
          }
          items5[1] = jsx7Result;
          obj55.children = items5;
          items4[1] = jsxs4(View4, obj55);
          jsxResult = null;
          if (tmp18) {
            obj59 = { accessibilityLiveRegion: "polite", style: null, children: null };
            obj60 = { color: null, fontSize: null };
            obj60.color = theme.colors.risk;
            obj60.fontSize = theme.font.micro;
            obj59.style = obj60;
            obj59.children = tmp18;
            jsxResult = obj5.jsx(tmp34.Text, obj59);
          }
          items4[2] = jsxResult;
          obj48.children = items4;
          obj44.footer = jsxs2(View, obj48);
          obj61 = { ref, style: { flex: 1 }, contentContainerStyle: { paddingHorizontal: tmp35.space.xl, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.xl, gap: tmp35.space.md }, keyboardShouldPersistTaps: "handled", onContentSizeChange() { /* body not rendered: F9907 */ }, showsVerticalScrollIndicator: false, children: null };
          jsx8Result = null;
          jsxs5 = obj5.jsxs;
          ScrollView = tmp34.ScrollView;
          if (!_BooleanResult) {
            tmp41 = closure_12;
            obj62 = { tone: "warn", title: null, message: null, action: null };
            str11 = "chat.modelRequiredTitle";
            jsx8 = obj5.jsx;
            Notice = closure_12.Notice;
            obj62.title = t("chat.modelRequiredTitle");
            str12 = "chat.modelRequired";
            obj62.message = t("chat.modelRequired");
            obj63 = { label: null, onPress: null, variant: "secondary", compact: true };
            jsx9 = obj5.jsx;
            PrimaryButton2 = tmp38.PrimaryButton;
            obj63.label = t("chat.selectModel");
            obj63.onPress = function onPress() { /* body not rendered: F9908 */ };
            obj62.action = jsx9(PrimaryButton2, obj63);
            jsx8Result = jsx8(Notice, obj62);
          }
          items6 = [, , ];
          items6[0] = jsx8Result;
          jsx15Result = null;
          if (0.8 <= result) {
            tmp46 = closure_12;
            num = 0.95;
            jsx15 = obj5.jsx;
            Notice2 = closure_12.Notice;
            if (0.95 <= result) {
              str7 = "risk";
            }
            obj64 = { tone: null, message: null, action: null };
            obj64.tone = str7;
            if (0.95 <= result) {
              str14 = "chat.contextCritical";
              tResult2 = t("chat.contextCritical");
            } else {
              str13 = "chat.contextWarn";
              tResult2 = t("chat.contextWarn");
            }
            obj64.message = tResult2;
            obj65 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
            obj65.onPress = function onPress() { /* body not rendered: F9909 */ };
            jsx10 = obj5.jsx;
            Pressable3 = tmp34.Pressable;
            obj65.accessibilityLabel = t("chat.compress");
            obj66 = { minHeight: null, justifyContent: "center" };
            obj66.minHeight = tmp35.MIN_TOUCH;
            obj65.style = obj66;
            obj67 = { style: null, children: null };
            obj68 = { color: null, fontSize: null, fontWeight: "700" };
            obj68.color = theme.colors.brand;
            obj68.fontSize = theme.font.caption;
            obj67.style = obj68;
            jsx11 = obj5.jsx;
            Text2 = tmp34.Text;
            obj67.children = t("chat.compress");
            obj65.children = jsx11(Text2, obj67);
            obj64.action = jsx10(Pressable3, obj65);
            jsx15Result = jsx15(Notice2, obj64);
          }
          items6[1] = jsx15Result;
          if (arr2.length >= 0) {
            obj69 = { style: null, children: null };
            obj70 = { alignItems: "center", paddingVertical: null, gap: null };
            obj70.paddingVertical = tmp35.space.xxl;
            obj70.gap = tmp35.space.sm;
            obj69.style = obj70;
            obj71 = { style: null, children: null };
            obj72 = { color: null, fontSize: null, fontWeight: "700" };
            obj72.color = theme.colors.ink;
            obj72.fontSize = theme.font.h2;
            obj71.style = obj72;
            str15 = "chat.emptyTitle";
            jsxs6 = obj5.jsxs;
            View5 = tmp34.View;
            jsx12 = obj5.jsx;
            Text3 = tmp34.Text;
            obj71.children = t("chat.emptyTitle");
            items7 = [, ];
            items7[0] = jsx12(Text3, obj71);
            obj73 = { style: null, children: null };
            obj74 = { color: null, fontSize: null, textAlign: "center", maxWidth: 280 };
            obj74.color = theme.colors.ink3;
            obj74.fontSize = theme.font.caption;
            obj73.style = obj74;
            str16 = "chat.emptyHint";
            jsx13 = obj5.jsx;
            Text4 = tmp34.Text;
            obj73.children = t("chat.emptyHint");
            items7[1] = jsx13(Text4, obj73);
            obj69.children = items7;
            jsxs6Result = jsxs6(View5, obj69);
          } else {
            jsxs6Result = arr2.map(function() { /* body not rendered: F9910 */ });
          }
          items6[2] = jsxs6Result;
          obj61.children = items6;
          items8 = [, , , ];
          items8[0] = jsxs5(ScrollView, obj61);
          jsx14Result = null;
          if (tmp16) {
            obj75 = { style: null, children: null };
            rect = { position: "absolute", left: null, right: null, bottom: 200, backgroundColor: null, borderRadius: null, paddingVertical: null, paddingHorizontal: null };
            rect.left = tmp35.space.xl;
            rect.right = tmp35.space.xl;
            rect.backgroundColor = theme.colors.ink;
            rect.borderRadius = tmp35.radius.control;
            rect.paddingVertical = tmp35.space.sm;
            rect.paddingHorizontal = tmp35.space.lg;
            obj75.style = rect;
            obj76 = { accessibilityLiveRegion: "polite", style: null, children: null };
            obj77 = { color: null, fontSize: null };
            obj77.color = theme.colors.surface;
            obj77.fontSize = theme.font.caption;
            obj76.style = obj77;
            obj76.children = tmp16;
            jsx14 = obj5.jsx;
            View6 = tmp34.View;
            obj75.children = obj5.jsx(tmp34.Text, obj76);
            jsx14Result = jsx14(View6, obj75);
          }
          items8[1] = jsx14Result;
          obj78 = { visible: tmp20, title: t("chat.compressTitle"), message: t("chat.compressBody"), confirmLabel: t("common.done"), cancelLabel: t("common.cancel"), onConfirm: null, onCancel() { /* body not rendered: F9911 */ } };
          handleFork = function handleFork() { /* body not rendered: F9894 */ };
          handleCompress = function handleCompress() { /* body not rendered: F9895 */ };
          obj78.onConfirm = handleCompress;
          items8[2] = obj5.jsx(closure_11.ConfirmSheet, obj78);
          obj79 = { visible: tmp22 !== null, title: t("chat.fork"), message: t("chat.forkHint"), confirmLabel: t("common.confirm"), onConfirm: handleFork, onCancel() { /* body not rendered: F9912 */ } };
          items8[3] = obj5.jsx(closure_11.ConfirmSheet, obj79);
          obj44.children = items8;
          return jsxs(Screen, obj44);
        }
      }
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_4 = tmp8;
    closure_5 = require(1119);
    closure_6 = require(1141);
    closure_7 = require(1152);
    closure_8 = require(1153);
    closure_9 = require(1122);
    closure_10 = require(1154);
    closure_11 = require(1155);
    closure_12 = require(1157);
    closure_13 = require(1156);
    closure_14 = require(1158);
    closure_15 = require(1159);
    closure_16 = require(1121);
    closure_17 = require(227);
  }
}
