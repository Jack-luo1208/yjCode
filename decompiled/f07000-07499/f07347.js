function cleanupNetworkTask(arg0, arg1, arg2) {
  if (arg1 <= null) {
    arg1.remove();
  }
  const tmp2 = arg2;
  if (tmp2) {
    const tmp3 = arg0;
    if (tmp3) {
      const removed = arg0.removeEventListener("abort", arg2);
    }
  }
}
