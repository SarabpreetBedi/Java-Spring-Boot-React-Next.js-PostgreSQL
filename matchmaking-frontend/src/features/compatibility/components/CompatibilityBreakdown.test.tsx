import { render, screen } from '@testing-library/react';
import { CompatibilityBreakdown } from './CompatibilityBreakdown';

const mockData = {
  userAId: 1,
  userBId: 2,
  overallScore: 0.75,
  breakdown: { PSYCHOLOGICAL: 0.2, VALUES: 0.2 },
};

describe('CompatibilityBreakdown', () => {
  it('renders overall score as percentage', () => {
    render(<CompatibilityBreakdown data={mockData} />);
    expect(screen.getByText(/75%/)).toBeInTheDocument();
  });

  it('renders user names when provided', () => {
    render(
      <CompatibilityBreakdown data={mockData} userAName="Alice" userBName="Bob" />
    );
    expect(screen.getByText(/Alice & Bob/)).toBeInTheDocument();
  });

  it('renders dimension breakdown when present', () => {
    render(<CompatibilityBreakdown data={mockData} />);
    expect(screen.getByText(/psychological/)).toBeInTheDocument();
    expect(screen.getByText(/values/)).toBeInTheDocument();
  });
});
