function initScreensFeatureFlags() {
  const tmp = closure_1_5;
  if (!tmp) {
    closure_1_5 = true;
    const tmp4 = !closure_1_4;
    closure_1_3().featureFlags.experiment.synchronousScreenUpdatesEnabled = tmp4;
    closure_1_3().featureFlags.experiment.synchronousHeaderConfigUpdatesEnabled = tmp4;
    closure_1_3().featureFlags.experiment.synchronousHeaderSubviewUpdatesEnabled = tmp4;
  }
}
