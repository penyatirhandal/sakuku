import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'id.canacreid.sakuku',
  appName: 'SakuKu',
  webDir: 'www',
  backgroundColor: '#f8fafc',
  android: {
    backgroundColor: '#f8fafc',
    allowMixedContent: false,
  },
  plugins: {
    SplashScreen: {
      launchShowDuration: 900,
      launchAutoHide: true,
      backgroundColor: '#f8fafc',
      androidScaleType: 'CENTER_CROP',
      showSpinner: false,
    },
    StatusBar: {
      style: 'DARK',
      backgroundColor: '#f8fafc',
      overlaysWebView: false,
    },
  },
};

export default config;
