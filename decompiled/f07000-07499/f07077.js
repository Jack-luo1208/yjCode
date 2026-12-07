function SitemapInner() {
  let View;
  const sitemap = closure_11.useSitemap();
  closure_0 = sitemap;
  const items = [];
  items[0] = sitemap;
  const _default = closure_5().default;
  const memo = _default.useMemo(() => { /* body not rendered: F9720 */ }, items);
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
  items1[0] = memo.map(function() { /* body not rendered: F9721 */ });
  items1[1] = closure_3().jsx(closure_25, {});
  obj1.children = items1;
  obj.children = jsxs(ScrollView, obj1);
  return jsx(View, obj);
}
