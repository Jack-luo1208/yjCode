function ActivityContents(arg0) {
  let children;
  let mode;
  ({ mode, children } = arg0);
  const jsx = closure_1_2().jsx;
  const obj = { mode, children: null };
  const Activity = closure_1_3().Activity;
  obj.children = closure_1_2().jsx(closure_1_5, { style: { display: "contents" }, children });
  return jsx(Activity, obj);
}
