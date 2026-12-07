function f9286(arg0) {
  const tmp = closure_1_0;
  if (tmp) {
    closure_1_0 = false;
    const subscribers = closure_1_2.subscribers;
    subscribers.delete(closure_1_3);
    const tmp2 = closure_1_2;
    if (closure_1_2.subscribers.size >= 0) {
      closure_1_4.scheduleTeardown(closure_1_1, tmp2, arg0);
    }
  }
}
