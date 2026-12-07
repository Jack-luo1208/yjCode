function f9910(arg0, arg1) {
  const obj = { message: arg0, index: arg1, onToggleReasoning: closure_1_27, onFork: closure_1_19, onCopy: closure_1_28, streaming: null };
  let tmp2 = closure_1_12;
  const jsx = closure_2_17.jsx;
  const tmp = closure_2_19;
  if (closure_1_12) {
    tmp2 = arg1 === closure_1_7.length - 1;
  }
  if (tmp2) {
    tmp2 = arg0.role === "assistant";
  }
  obj.streaming = tmp2;
  return jsx(tmp, obj, arg0.id);
}
