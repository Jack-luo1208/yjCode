function BaseExpoRouterLink(arg0) {
  let Text;
  let dangerouslySingular;
  let dismissTo;
  let download;
  let prefetch;
  let push;
  let rel;
  let relativeToDirectory;
  let replace;
  let target;
  let withAnchor;
  const href = arg0.href;
  closure_0 = href;
  const asChild = arg0.asChild;
  ({ replace, push, dismissTo, relativeToDirectory, rel, target, download, withAnchor, dangerouslySingular, prefetch } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0, replace: 0, push: 0, dismissTo: 0, relativeToDirectory: 0, asChild: 0, rel: 0, target: 0, download: 0, withAnchor: 0, dangerouslySingular: 0, prefetch: 0 }));
  closure_1 = arraySpreadResult;
  closure_2 = undefined;
  const interopClassName = closure_8.useInteropClassName(arraySpreadResult);
  const hrefAttrs = closure_8.useHrefAttrs({ asChild, rel, target, download });
  const items = [];
  items[0] = href;
  let str;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9596 */ }, items);
  if (push) {
    str = "PUSH";
  }
  if (replace) {
    str = "REPLACE";
  }
  if (dismissTo) {
    str = "POP_TO";
  }
  const defaultResult = closure_9.default({ href: memo, event: str, relativeToDirectory, withAnchor, dangerouslySingular });
  closure_2 = defaultResult;
  if (asChild) {
    Text = closure_6.Slot;
  } else {
    Text = closure_4().Text;
  }
  if (asChild) {
    const Children = closure_3().default.Children;
    if (Children.count(arraySpreadResult.children) > 1) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Link: When using `asChild`, you must pass a single child element that will emit the `onPress` event.");
      throw error;
    }
  }
  function onPress() { /* body not rendered: F9597 */ }
  const obj = {};
  const jsx = closure_2().jsx;
  HermesBuiltin.arraySpread(obj, defaultResult);
  HermesBuiltin.arraySpread(obj, hrefAttrs);
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.style = interopClassName;
  const Platform = closure_4().Platform;
  const obj1 = { web: { onClick: onPress }, default: { onPress } };
  HermesBuiltin.arraySpread(obj, Platform.select(obj1));
  const jsxResult = jsx(Text, obj);
  let jsxsResult = jsxResult;
  if (prefetch) {
    const jsxs = closure_2().jsxs;
    const obj5 = { children: null };
    const Fragment = closure_2().Fragment;
    const obj6 = { href: null };
    obj6.href = href;
    const items1 = [, ];
    items1[0] = closure_2().jsx(closure_5.Prefetch, obj6);
    items1[1] = jsxResult;
    obj5.children = items1;
    jsxsResult = jsxs(Fragment, obj5);
  }
  return jsxsResult;
}
