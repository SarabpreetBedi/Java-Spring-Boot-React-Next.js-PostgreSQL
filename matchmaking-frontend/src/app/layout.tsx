import type { Metadata } from 'next';
import './globals.css';
import { Layout } from '@/shared/components/Layout';

export const metadata: Metadata = {
  title: 'Matchmaking',
  description: 'Multi-dimensional compatibility matchmaking',
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body>
        <Layout>{children}</Layout>
      </body>
    </html>
  );
}
