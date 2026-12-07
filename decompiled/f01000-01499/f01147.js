function f1147(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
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
  } catch (e) {
    let tmp8;
    closure_18 = ChatDetailScreen;
    closure_19 = function MessageBubble() { /* body not rendered: F7479 */ };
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
    obj.get = function get() { /* body not rendered: F7480 */ };
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(dependencyMap[0]);
    closure_1 = require(dependencyMap[1]);
    closure_2 = require(dependencyMap[2]);
    closure_3 = require(dependencyMap[3]);
    const _module = require(dependencyMap[4]);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object2 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(() => { /* body not rendered: F9887 */ });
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
    closure_5 = require(dependencyMap[5]);
    closure_6 = require(dependencyMap[6]);
    closure_7 = require(dependencyMap[7]);
    closure_8 = require(dependencyMap[8]);
    closure_9 = require(dependencyMap[9]);
    closure_10 = require(dependencyMap[10]);
    closure_11 = require(dependencyMap[11]);
    closure_12 = require(dependencyMap[12]);
    closure_13 = require(dependencyMap[13]);
    closure_14 = require(dependencyMap[14]);
    closure_15 = require(dependencyMap[15]);
    closure_16 = require(dependencyMap[16]);
    closure_17 = require(dependencyMap[17]);
  }
}
