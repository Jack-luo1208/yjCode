function ChatDetailScreen() {
  let activeModelId;
  let arr2;
  let arr3;
  let bottom;
  let brand;
  let jsx7Result;
  let jsxs6Result;
  let str2;
  let t;
  let tResult;
  let tResult1;
  let theme;
  let tmp10;
  let tmp12;
  let tmp16;
  let tmp18;
  let tmp20;
  let tmp22;
  let tmp38;
  let tmp6;
  closure_25 = function patchMessage() { /* body not rendered: F9889 */ };
  closure_26 = function describeProviderError() { /* body not rendered: F9890 */ };
  closure_27 = function toggleReasoning() { /* body not rendered: F9893 */ };
  closure_28 = function handleCopy() { /* body not rendered: F9896 */ };
  const app = closure_5.useApp();
  ({ theme, t } = app);
  closure_0 = t;
  ({ activeProviderId: closure_1, activeModelId } = app);
  closure_2 = activeModelId;
  closure_3 = closure_2.useRouter();
  const safeAreaInsets = closure_3.useSafeAreaInsets();
  const localSearchParams = closure_2.useLocalSearchParams();
  let str = "c_1";
  const obj = closure_2;
  if (typeof localSearchParams.id === "string") {
    str = localSearchParams.id;
  }
  closure_4 = str;
  const obj2 = closure_0;
  const items = [];
  items[0] = str;
  const memo = closure_0.useMemo(function() { /* body not rendered: F9897 */ }, items);
  const state = closure_0.useState(memo.title);
  [tmp6, ] = state;
  const state1 = obj2.useState(memo.messages);
  [arr2, ] = state1;
  const state2 = obj2.useState([]);
  [arr3, ] = state2;
  const state3 = obj2.useState("");
  [str2, tmp10] = state3;
  const state4 = obj2.useState(false);
  [tmp12, ] = state4;
  const state5 = obj2.useState(0);
  [bottom, ] = state5;
  const effect = obj2.useEffect(() => { /* body not rendered: F9898 */ }, []);
  const state6 = obj2.useState(null);
  [tmp16, ] = state6;
  const state7 = obj2.useState(null);
  [tmp18, ] = state7;
  const state8 = obj2.useState(false);
  [tmp20, ] = state8;
  const state9 = obj2.useState(null);
  [tmp22, ] = state9;
  closure_20 = obj2.useRef(null);
  closure_21 = obj2.useRef(false);
  const ref = obj2.useRef(null);
  closure_22 = ref;
  const focusEffect = obj.useFocusEffect(obj2.useCallback(() => { /* body not rendered: F9899 */ }, []));
  const items1 = [];
  items1[0] = str;
  const effect1 = obj2.useEffect(function() { /* body not rendered: F9900 */ }, items1);
  const items2 = [, , ];
  items2[0] = str;
  items2[1] = arr2;
  items2[2] = tResult;
  const effect2 = obj2.useEffect(() => { /* body not rendered: F9901 */ }, items2);
  const sum = arr2.reduce(function() { /* body not rendered: F9888 */ }, 0) + 820;
  const tmp28 = closure_9;
  const result = sum / closure_9.CONTEXT_WINDOW;
  const found = arr3.find(() => { /* body not rendered: F9902 */ });
  closure_23 = found;
  let hasItem = found;
  const _Boolean = Boolean;
  if (found) {
    hasItem = activeModelId;
  }
  if (hasItem) {
    const models = found.models;
    hasItem = models.includes(activeModelId);
  }
  const _BooleanResult = _Boolean(hasItem);
  closure_24 = _BooleanResult;
  if (!tResult) {
    tResult = t("chat.newChat");
  }
  if (memo.forkedFrom) {
    const obj1 = { title: null };
    obj1.title = memo.forkedFrom;
    tResult1 = t("chat.forkOf", obj1);
  } else if (found) {
    const obj43 = { provider: null };
    obj43.provider = found.name;
    tResult1 = t("chat.providerLabel", obj43);
  } else {
    tResult1 = t("chat.noProvider");
  }
  const obj5 = closure_17;
  const obj44 = { title: tResult, subtitle: tResult1, onBack() { /* body not rendered: F9903 */ }, scroll: false, right: null, footer: null, children: null };
  const tmp34 = closure_1;
  const obj45 = { onPress() { /* body not rendered: F9904 */ }, accessibilityRole: "button", accessibilityLabel: t("chat.selectModel"), style() { /* body not rendered: F9905 */ }, children: null };
  const jsxs = closure_17.jsxs;
  const Screen = closure_14.Screen;
  const jsx = closure_17.jsx;
  const Pressable = closure_1.Pressable;
  let str7 = "warn";
  let str8 = "warn";
  const jsx2 = closure_17.jsx;
  const Tag = closure_15.Tag;
  if (_BooleanResult) {
    str8 = "brand";
  }
  const obj46 = { tone: str8, label: null };
  if (!activeModelId) {
    activeModelId = t("chat.selectModel");
  }
  obj46.label = activeModelId;
  obj45.children = jsx2(Tag, obj46);
  obj44.right = jsx(Pressable, obj45);
  const obj47 = { borderTopWidth: 1, borderTopColor: theme.colors.line, backgroundColor: theme.colors.surface, paddingHorizontal: closure_16.space.xl, paddingTop: closure_16.space.sm, paddingBottom: null, gap: null };
  const tmp35 = closure_16;
  const jsxs2 = obj5.jsxs;
  const View = tmp34.View;
  const md = closure_16.space.md;
  if (bottom <= 0) {
    bottom = safeAreaInsets.bottom;
  }
  const obj48 = { style: obj47, children: null };
  obj47.paddingBottom = md + bottom;
  obj47.gap = tmp35.space.sm;
  const obj49 = { style: { flexDirection: "row", alignItems: "center", gap: tmp35.space.md }, children: null };
  const obj50 = { style: { flex: 1 }, children: null };
  const obj51 = { used: sum, limit: tmp28.CONTEXT_WINDOW, warningRatio: 0.8, label: t("chat.contextTitle"), rightLabel: null };
  const jsxs3 = obj5.jsxs;
  const View2 = tmp34.View;
  const jsx3 = obj5.jsx;
  const View3 = tmp34.View;
  const jsx4 = obj5.jsx;
  const QuotaBar = closure_10.QuotaBar;
  const obj52 = { used: closure_8.formatCount(sum), max: closure_8.formatCount(tmp28.CONTEXT_WINDOW) };
  obj51.rightLabel = t("chat.contextUsage", obj52);
  obj50.children = jsx4(QuotaBar, obj51);
  const items3 = [, ];
  items3[0] = jsx3(View3, obj50);
  const obj53 = { onPress() { /* body not rendered: F9906 */ }, accessibilityRole: "button", accessibilityLabel: t("chat.compress"), style: { minHeight: tmp35.MIN_TOUCH, justifyContent: "center" }, children: null };
  const jsx5 = obj5.jsx;
  const Pressable2 = tmp34.Pressable;
  const jsx6 = obj5.jsx;
  const Text = tmp34.Text;
  if (0.8 <= result) {
    brand = theme.colors.warn;
  } else {
    brand = theme.colors.brand;
  }
  const obj54 = { style: { color: brand, fontSize: theme.font.caption, fontWeight: "700" }, children: t("chat.compress") };
  obj53.children = jsx6(Text, obj54);
  items3[1] = jsx5(Pressable2, obj53);
  obj49.children = items3;
  const items4 = [, , ];
  items4[0] = jsxs3(View2, obj49);
  const obj55 = { style: { flexDirection: "row", alignItems: "flex-end", gap: tmp35.space.sm }, children: null };
  const jsxs4 = obj5.jsxs;
  const View4 = tmp34.View;
  const items5 = [, ];
  const obj56 = { value: str2, onChangeText: tmp10, placeholder: t("chat.placeholder"), placeholderTextColor: theme.colors.ink3, multiline: true, accessibilityLabel: t("chat.placeholder"), style: { flex: 1, minHeight: tmp35.MIN_TOUCH, maxHeight: 132, backgroundColor: theme.colors.inputBg, borderWidth: 1, borderColor: theme.colors.line, borderRadius: tmp35.radius.control, paddingHorizontal: tmp35.space.md, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.sm, color: theme.colors.ink, fontSize: theme.font.body } };
  items5[0] = obj5.jsx(tmp34.TextInput, obj56);
  const jsx7 = obj5.jsx;
  const tmp36 = closure_13;
  const PrimaryButton = closure_13.PrimaryButton;
  if (tmp12) {
    const obj57 = { label: null, onPress: null, variant: "danger", compact: true, style: null };
    function handleStop() { /* body not rendered: F9892 */ }
    obj57.label = t("chat.stop");
    obj57.onPress = handleStop;
    obj57.style = { minWidth: 72 };
    jsx7Result = jsx7(PrimaryButton, obj57);
    tmp38 = tmp36;
  } else {
    const obj58 = { label: null, onPress: null, compact: true, disabled: null, style: null };
    function handleSend() { /* body not rendered: F9891 */ }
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
  let jsxResult = null;
  if (tmp18) {
    const obj59 = { accessibilityLiveRegion: "polite", style: null, children: null };
    const obj60 = { color: null, fontSize: null };
    obj60.color = theme.colors.risk;
    obj60.fontSize = theme.font.micro;
    obj59.style = obj60;
    obj59.children = tmp18;
    jsxResult = obj5.jsx(tmp34.Text, obj59);
  }
  items4[2] = jsxResult;
  obj48.children = items4;
  obj44.footer = jsxs2(View, obj48);
  const obj61 = { ref, style: { flex: 1 }, contentContainerStyle: { paddingHorizontal: tmp35.space.xl, paddingTop: tmp35.space.sm, paddingBottom: tmp35.space.xl, gap: tmp35.space.md }, keyboardShouldPersistTaps: "handled", onContentSizeChange() { /* body not rendered: F9907 */ }, showsVerticalScrollIndicator: false, children: null };
  let jsx8Result = null;
  const jsxs5 = obj5.jsxs;
  const ScrollView = tmp34.ScrollView;
  if (!_BooleanResult) {
    const obj62 = { tone: "warn", title: null, message: null, action: null };
    const jsx8 = obj5.jsx;
    const Notice = closure_12.Notice;
    obj62.title = t("chat.modelRequiredTitle");
    obj62.message = t("chat.modelRequired");
    const obj63 = { label: null, onPress: null, variant: "secondary", compact: true };
    const jsx9 = obj5.jsx;
    const PrimaryButton2 = tmp38.PrimaryButton;
    obj63.label = t("chat.selectModel");
    obj63.onPress = function onPress() { /* body not rendered: F9908 */ };
    obj62.action = jsx9(PrimaryButton2, obj63);
    jsx8Result = jsx8(Notice, obj62);
  }
  const items6 = [, , ];
  items6[0] = jsx8Result;
  let jsx15Result = null;
  if (0.8 <= result) {
    let tResult2;
    const jsx15 = obj5.jsx;
    const Notice2 = closure_12.Notice;
    if (0.95 <= result) {
      str7 = "risk";
    }
    const obj64 = { tone: null, message: null, action: null };
    obj64.tone = str7;
    if (0.95 <= result) {
      tResult2 = t("chat.contextCritical");
    } else {
      tResult2 = t("chat.contextWarn");
    }
    obj64.message = tResult2;
    const obj65 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
    obj65.onPress = function onPress() { /* body not rendered: F9909 */ };
    const jsx10 = obj5.jsx;
    const Pressable3 = tmp34.Pressable;
    obj65.accessibilityLabel = t("chat.compress");
    const obj66 = { minHeight: null, justifyContent: "center" };
    obj66.minHeight = tmp35.MIN_TOUCH;
    obj65.style = obj66;
    const obj67 = { style: null, children: null };
    const obj68 = { color: null, fontSize: null, fontWeight: "700" };
    obj68.color = theme.colors.brand;
    obj68.fontSize = theme.font.caption;
    obj67.style = obj68;
    const jsx11 = obj5.jsx;
    const Text2 = tmp34.Text;
    obj67.children = t("chat.compress");
    obj65.children = jsx11(Text2, obj67);
    obj64.action = jsx10(Pressable3, obj65);
    jsx15Result = jsx15(Notice2, obj64);
  }
  items6[1] = jsx15Result;
  if (arr2.length >= 0) {
    const obj69 = { style: null, children: null };
    const obj70 = { alignItems: "center", paddingVertical: null, gap: null };
    obj70.paddingVertical = tmp35.space.xxl;
    obj70.gap = tmp35.space.sm;
    obj69.style = obj70;
    const obj71 = { style: null, children: null };
    const obj72 = { color: null, fontSize: null, fontWeight: "700" };
    obj72.color = theme.colors.ink;
    obj72.fontSize = theme.font.h2;
    obj71.style = obj72;
    const jsxs6 = obj5.jsxs;
    const View5 = tmp34.View;
    const jsx12 = obj5.jsx;
    const Text3 = tmp34.Text;
    obj71.children = t("chat.emptyTitle");
    const items7 = [, ];
    items7[0] = jsx12(Text3, obj71);
    const obj73 = { style: null, children: null };
    const obj74 = { color: null, fontSize: null, textAlign: "center", maxWidth: 280 };
    obj74.color = theme.colors.ink3;
    obj74.fontSize = theme.font.caption;
    obj73.style = obj74;
    const jsx13 = obj5.jsx;
    const Text4 = tmp34.Text;
    obj73.children = t("chat.emptyHint");
    items7[1] = jsx13(Text4, obj73);
    obj69.children = items7;
    jsxs6Result = jsxs6(View5, obj69);
  } else {
    jsxs6Result = arr2.map(function() { /* body not rendered: F9910 */ });
  }
  items6[2] = jsxs6Result;
  obj61.children = items6;
  const items8 = [, , , ];
  items8[0] = jsxs5(ScrollView, obj61);
  let jsx14Result = null;
  if (tmp16) {
    const obj75 = { style: null, children: null };
    const rect = { position: "absolute", left: null, right: null, bottom: 200, backgroundColor: null, borderRadius: null, paddingVertical: null, paddingHorizontal: null };
    rect.left = tmp35.space.xl;
    rect.right = tmp35.space.xl;
    rect.backgroundColor = theme.colors.ink;
    rect.borderRadius = tmp35.radius.control;
    rect.paddingVertical = tmp35.space.sm;
    rect.paddingHorizontal = tmp35.space.lg;
    obj75.style = rect;
    const obj76 = { accessibilityLiveRegion: "polite", style: null, children: null };
    const obj77 = { color: null, fontSize: null };
    obj77.color = theme.colors.surface;
    obj77.fontSize = theme.font.caption;
    obj76.style = obj77;
    obj76.children = tmp16;
    const jsx14 = obj5.jsx;
    const View6 = tmp34.View;
    obj75.children = obj5.jsx(tmp34.Text, obj76);
    jsx14Result = jsx14(View6, obj75);
  }
  items8[1] = jsx14Result;
  const obj78 = { visible: tmp20, title: t("chat.compressTitle"), message: t("chat.compressBody"), confirmLabel: t("common.done"), cancelLabel: t("common.cancel"), onConfirm: null, onCancel() { /* body not rendered: F9911 */ } };
  function handleFork() { /* body not rendered: F9894 */ }
  function handleCompress() { /* body not rendered: F9895 */ }
  obj78.onConfirm = handleCompress;
  items8[2] = obj5.jsx(closure_11.ConfirmSheet, obj78);
  const obj79 = { visible: tmp22 !== null, title: t("chat.fork"), message: t("chat.forkHint"), confirmLabel: t("common.confirm"), onConfirm: handleFork, onCancel() { /* body not rendered: F9912 */ } };
  items8[3] = obj5.jsx(closure_11.ConfirmSheet, obj79);
  obj44.children = items8;
  return jsxs(Screen, obj44);
}
